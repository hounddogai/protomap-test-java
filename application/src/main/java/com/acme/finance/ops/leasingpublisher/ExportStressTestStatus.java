package com.acme.finance.ops.leasingpublisher;

import com.acme.accounting.v1.AccrualQueryServiceGrpc;
import com.acme.accounting.v1.LookupAccrualRequest;
import com.acme.customers.v1.Customer;
import com.acme.customers.v1.CustomerCalculationServiceGrpc;
import com.acme.customers.v1.SimulateCustomerRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.ApprovalInboxIntegrationServiceGrpc;
import com.acme.financeportal.v1.ReplayApprovalInboxEventsRequest;
import com.acme.risk.v1.StressTestValidationServiceGrpc;
import com.acme.risk.v1.ValidateStressTestRequest;

/** Reads acme.risk.v1.StressTestValidationService/ValidateStressTest and hands what it keeps to the sink of its kind. */
final class ExportStressTestStatus {
    private ExportStressTestStatus() {}

    /** What the job keeps of each ValidateStressTest response. */
    record Row(String status, String referenceId) {}

    /** Hands each snapshot on, after noting it. */
    abstract static class Sink {
        final void write(Row snapshot) {
            System.out.println("handing off " + snapshot.status());
            perform(snapshot);
        }

        protected abstract void perform(Row snapshot);
    }

    /** Passes snapshots to acme.customers.v1.CustomerCalculationService. */
    static final class CustomerCalculationSink extends Sink {
        private final CustomerCalculationServiceGrpc.CustomerCalculationServiceBlockingStub stub;

        CustomerCalculationSink(ChannelRegistry channels) {
            this.stub = CustomerCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerCalculationService"));
        }

        @Override
        protected void perform(Row snapshot) {
            stub.simulateCustomer(SimulateCustomerRequest.newBuilder()
                    .setCustomer(Customer.newBuilder().setCustomerId(snapshot.referenceId()))
                    .setCustomerId(snapshot.status())
                    .build());
        }
    }

    /** Writes snapshots to acme.accounting.v1.AccrualQueryService. */
    static final class AccrualQuerySink extends Sink {
        private final AccrualQueryServiceGrpc.AccrualQueryServiceBlockingStub stub;

        AccrualQuerySink(ChannelRegistry channels) {
            this.stub = AccrualQueryServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.AccrualQueryService"));
        }

        @Override
        protected void perform(Row snapshot) {
            stub.lookupAccrual(LookupAccrualRequest.newBuilder().setAccrualId(snapshot.status()).build());
        }
    }

    /** Writes snapshots to acme.financeportal.v1.ApprovalInboxIntegrationService. */
    static final class ApprovalInboxIntegrationSink extends Sink {
        private final ApprovalInboxIntegrationServiceGrpc.ApprovalInboxIntegrationServiceBlockingStub stub;

        ApprovalInboxIntegrationSink(ChannelRegistry channels) {
            this.stub = ApprovalInboxIntegrationServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.ApprovalInboxIntegrationService"));
        }

        @Override
        protected void perform(Row snapshot) {
            stub.replayApprovalInboxEvents(ReplayApprovalInboxEventsRequest.newBuilder()
                    .setDetails(ReplayApprovalInboxEventsRequest.Details.newBuilder().setMessageId(snapshot.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = StressTestValidationServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.StressTestValidationService"));
        var response = upstream.validateStressTest(ValidateStressTestRequest.newBuilder().setStressTestId("live-export-stress-test-status").build());
        Row snapshot = new Row(
                response.getOutcome().getStatus(),
                Text.normalize(response.getOutcome().getReferenceId()));
        Sink sink = new ApprovalInboxIntegrationSink(channels);
        sink.write(snapshot);
    }
}
