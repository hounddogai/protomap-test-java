package com.acme.finance.ops.regreportmirror;

import com.acme.common.v1.PageRequest;
import com.acme.compliance.v1.ComplianceCaseQueryServiceGrpc;
import com.acme.compliance.v1.PeekComplianceCaseRequest;
import com.acme.customers.v1.Customer;
import com.acme.customers.v1.CustomerWorkflowServiceGrpc;
import com.acme.customers.v1.SignalCustomerWorkflowRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.fuel.v1.FuelCardServiceGrpc;
import com.acme.fuel.v1.SearchFuelCardsRequest;
import com.acme.risk.v1.ExposureCalculationServiceGrpc;
import com.acme.risk.v1.SimulateExposureRequest;
import com.acme.routing.v1.LookupRouteRequest;
import com.acme.routing.v1.RouteQueryServiceGrpc;
import java.util.List;

/** Reads acme.risk.v1.ExposureCalculationService/SimulateExposure and hands what it keeps to the sink of its kind. */
final class RelayExposureId {
    private RelayExposureId() {}

    /** What the job keeps of each SimulateExposure response. */
    record Entry(String exposureId, String status) {}

    /** Where the job hands each row. */
    interface Sink {
        void push(Entry row);
    }

    /** Writes rows to acme.routing.v1.RouteQueryService. */
    static final class RouteQuerySink implements Sink {
        private final RouteQueryServiceGrpc.RouteQueryServiceBlockingStub stub;

        RouteQuerySink(ChannelRegistry channels) {
            this.stub = RouteQueryServiceGrpc.newBlockingStub(channels.lookup("acme.routing.v1.RouteQueryService"));
        }

        @Override
        public void push(Entry row) {
            stub.lookupRoute(LookupRouteRequest.newBuilder().setRouteId(row.status()).build());
        }
    }

    /** Passes rows to acme.fuel.v1.FuelCardService. */
    static final class FuelCardSink implements Sink {
        private final FuelCardServiceGrpc.FuelCardServiceBlockingStub stub;

        FuelCardSink(ChannelRegistry channels) {
            this.stub = FuelCardServiceGrpc.newBlockingStub(channels.lookup("acme.fuel.v1.FuelCardService"));
        }

        @Override
        public void push(Entry row) {
            stub.searchFuelCards(SearchFuelCardsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(row.exposureId()))
                    .build());
        }
    }

    /** Hands rows to acme.compliance.v1.ComplianceCaseQueryService. */
    static final class ComplianceCaseQuerySink implements Sink {
        private final ComplianceCaseQueryServiceGrpc.ComplianceCaseQueryServiceBlockingStub stub;

        ComplianceCaseQuerySink(ChannelRegistry channels) {
            this.stub = ComplianceCaseQueryServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ComplianceCaseQueryService"));
        }

        @Override
        public void push(Entry row) {
            stub.peekComplianceCase(PeekComplianceCaseRequest.newBuilder().setComplianceCaseId(row.status()).build());
        }
    }

    /** Hands rows to acme.customers.v1.CustomerWorkflowService. */
    static final class CustomerWorkflowSink implements Sink {
        private final CustomerWorkflowServiceGrpc.CustomerWorkflowServiceBlockingStub stub;

        CustomerWorkflowSink(ChannelRegistry channels) {
            this.stub = CustomerWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerWorkflowService"));
        }

        @Override
        public void push(Entry row) {
            stub.signalCustomerWorkflow(SignalCustomerWorkflowRequest.newBuilder()
                    .setCustomer(Customer.newBuilder().setCustomerId(row.exposureId()))
                    .setReason(row.status())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = ExposureCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.ExposureCalculationService"));
        var found = source.simulateExposure(SimulateExposureRequest.newBuilder().setReason("main-relay-exposure-id").build());
        Entry row = new Entry(found.getExposure().getExposureId(), found.getResult().getStatus());
        for (Sink sink : List.of(
                new RouteQuerySink(channels),
                new FuelCardSink(channels),
                new ComplianceCaseQuerySink(channels),
                new CustomerWorkflowSink(channels))) {
            sink.push(row);
        }
    }
}
