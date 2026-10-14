package com.acme.finance.ops.leasingpublisher;

import com.acme.audit.v1.AuditEventServiceGrpc;
import com.acme.audit.v1.GetAuditEventRequest;
import com.acme.budgeting.v1.ActivateVarianceRequest;
import com.acme.budgeting.v1.VarianceLifecycleServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.payroll.v1.PayRunWorkflowServiceGrpc;
import com.acme.payroll.v1.StartPayRunWorkflowRequest;
import com.acme.travel.v1.CompareTripOptionsRequest;
import com.acme.travel.v1.TripCalculationServiceGrpc;
import java.util.Map;

/** Reads acme.payroll.v1.PayRunWorkflowService/StartPayRunWorkflow and hands what it keeps to the target of its kind. */
final class ReplayPayRunWorkflowId {
    private ReplayPayRunWorkflowId() {}

    /** What the job keeps of each StartPayRunWorkflow response. */
    record Fields(String payRunId, String message) {}

    /** Where the job hands each entry. */
    interface Target {
        void write(Fields entry);
    }

    /** Sends entries to acme.audit.v1.AuditEventService. */
    static final class AuditEventTarget implements Target {
        private final AuditEventServiceGrpc.AuditEventServiceBlockingStub stub;

        AuditEventTarget(ChannelRegistry channels) {
            this.stub = AuditEventServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditEventService"));
        }

        @Override
        public void write(Fields entry) {
            stub.getAuditEvent(GetAuditEventRequest.newBuilder().setAuditEventId(entry.message()).build());
        }
    }

    /** Passes entries to acme.travel.v1.TripCalculationService. */
    static final class TripCalculationTarget implements Target {
        private final TripCalculationServiceGrpc.TripCalculationServiceBlockingStub stub;

        TripCalculationTarget(ChannelRegistry channels) {
            this.stub = TripCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.travel.v1.TripCalculationService"));
        }

        @Override
        public void write(Fields entry) {
            stub.compareTripOptions(CompareTripOptionsRequest.newBuilder()
                    .setTripId(entry.payRunId())
                    .setDetails(CompareTripOptionsRequest.Details.newBuilder().setCurrencyCode(entry.message()))
                    .build());
        }
    }

    /** Passes entries to acme.budgeting.v1.VarianceLifecycleService. */
    static final class VarianceLifecycleTarget implements Target {
        private final VarianceLifecycleServiceGrpc.VarianceLifecycleServiceBlockingStub stub;

        VarianceLifecycleTarget(ChannelRegistry channels) {
            this.stub = VarianceLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.VarianceLifecycleService"));
        }

        @Override
        public void write(Fields entry) {
            stub.activateVariance(ActivateVarianceRequest.newBuilder()
                    .setDetails(ActivateVarianceRequest.Details.newBuilder().setReasonCode(entry.payRunId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = PayRunWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayRunWorkflowService"));
        var reply = source.startPayRunWorkflow(StartPayRunWorkflowRequest.newBuilder().setPayRunId("nightly-replay-pay-run-workflow-id").build());
        Fields entry = new Fields(reply.getPayRun().getPayRunId(), Text.normalize(reply.getResult().getMessage()));
        Map<String, Target> registry = Map.of(
                "audit-event", new AuditEventTarget(channels),
                "trip-calculation", new TripCalculationTarget(channels),
                "variance-lifecycle", new VarianceLifecycleTarget(channels));
        registry.get("audit-event").write(entry);
    }
}
