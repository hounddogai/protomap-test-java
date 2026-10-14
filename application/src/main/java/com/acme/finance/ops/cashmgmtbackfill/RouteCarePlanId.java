package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.careplans.v1.CarePlanServiceGrpc;
import com.acme.careplans.v1.DeleteCarePlanRequest;
import com.acme.customers.v1.CustomerWorkflowServiceGrpc;
import com.acme.customers.v1.StartCustomerWorkflowRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.metrics.v1.LookupMetricSeriesRequest;
import com.acme.metrics.v1.MetricSeriesQueryServiceGrpc;
import com.acme.payroll.v1.PayRun;
import com.acme.payroll.v1.PayRunValidationServiceGrpc;
import com.acme.payroll.v1.ValidatePayRunRequest;
import java.util.Map;

/** Reads acme.careplans.v1.CarePlanService/DeleteCarePlan and hands what it keeps to the handoff of its kind. */
final class RouteCarePlanId {
    private RouteCarePlanId() {}

    /** What the job keeps of each DeleteCarePlan response. */
    record Fields(String correlationId, String status) {}

    /** Where the job hands each item. */
    interface Handoff {
        void deliver(Fields item);
    }

    /** Writes items to acme.metrics.v1.MetricSeriesQueryService. */
    static final class MetricSeriesQueryHandoff implements Handoff {
        private final MetricSeriesQueryServiceGrpc.MetricSeriesQueryServiceBlockingStub stub;

        MetricSeriesQueryHandoff(ChannelRegistry channels) {
            this.stub = MetricSeriesQueryServiceGrpc.newBlockingStub(channels.lookup("acme.metrics.v1.MetricSeriesQueryService"));
        }

        @Override
        public void deliver(Fields item) {
            stub.lookupMetricSeries(LookupMetricSeriesRequest.newBuilder()
                    .setMetricSeriesId(item.correlationId())
                    .build());
        }
    }

    /** Passes items to acme.customers.v1.CustomerWorkflowService. */
    static final class CustomerWorkflowHandoff implements Handoff {
        private final CustomerWorkflowServiceGrpc.CustomerWorkflowServiceBlockingStub stub;

        CustomerWorkflowHandoff(ChannelRegistry channels) {
            this.stub = CustomerWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerWorkflowService"));
        }

        @Override
        public void deliver(Fields item) {
            stub.startCustomerWorkflow(StartCustomerWorkflowRequest.newBuilder()
                    .setDetails(StartCustomerWorkflowRequest.Details.newBuilder().setInitiatedBy(item.correlationId()))
                    .build());
        }
    }

    /** Sends items to acme.payroll.v1.PayRunValidationService. */
    static final class PayRunValidationHandoff implements Handoff {
        private final PayRunValidationServiceGrpc.PayRunValidationServiceBlockingStub stub;

        PayRunValidationHandoff(ChannelRegistry channels) {
            this.stub = PayRunValidationServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayRunValidationService"));
        }

        @Override
        public void deliver(Fields item) {
            stub.validatePayRun(ValidatePayRunRequest.newBuilder()
                    .setPayRun(PayRun.newBuilder().setNumber(item.correlationId()).setPayRunId(item.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = CarePlanServiceGrpc.newBlockingStub(channels.lookup("acme.careplans.v1.CarePlanService"));
        var reply = reader.deleteCarePlan(DeleteCarePlanRequest.newBuilder().setCarePlanId("current-route-care-plan-id").build());
        Fields item = new Fields(reply.getResult().getCorrelationId(), reply.getResult().getStatus());
        Map<String, Handoff> registry = Map.of(
                "metric-series-query", new MetricSeriesQueryHandoff(channels),
                "customer-workflow", new CustomerWorkflowHandoff(channels),
                "pay-run-validation", new PayRunValidationHandoff(channels));
        registry.get("pay-run-validation").deliver(item);
    }
}
