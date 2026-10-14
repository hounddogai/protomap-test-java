package com.acme.finance.ops.fpnareplicator;

import com.acme.assets.v1.CancelDepreciationWorkflowRequest;
import com.acme.assets.v1.Depreciation;
import com.acme.assets.v1.DepreciationWorkflowServiceGrpc;
import com.acme.banking.v1.BankAccountServiceGrpc;
import com.acme.banking.v1.SearchBankAccountsRequest;
import com.acme.customers.v1.CustomerValidationServiceGrpc;
import com.acme.customers.v1.ValidateCustomerRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.seating.v1.CalculateSeatMapRequest;
import com.acme.seating.v1.SeatMap;
import com.acme.seating.v1.SeatMapCalculationServiceGrpc;
import java.util.List;

/** Reads acme.customers.v1.CustomerValidationService/ValidateCustomer and hands what it keeps to the handoff of its kind. */
final class SyncCustomerMessage {
    private SyncCustomerMessage() {}

    /** What the job keeps of each ValidateCustomer response. */
    record Extract(String message, String correlationId, String customerId, String status) {}

    /** Where the job hands each row. */
    interface Handoff {
        void send(Extract row);
    }

    /** Writes rows to acme.seating.v1.SeatMapCalculationService. */
    static final class SeatMapCalculationHandoff implements Handoff {
        private final SeatMapCalculationServiceGrpc.SeatMapCalculationServiceBlockingStub stub;

        SeatMapCalculationHandoff(ChannelRegistry channels) {
            this.stub = SeatMapCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.seating.v1.SeatMapCalculationService"));
        }

        @Override
        public void send(Extract row) {
            stub.calculateSeatMap(CalculateSeatMapRequest.newBuilder()
                    .setSeatMap(SeatMap.newBuilder().setName(row.correlationId()))
                    .build());
        }
    }

    /** Sends rows to acme.assets.v1.DepreciationWorkflowService. */
    static final class DepreciationWorkflowHandoff implements Handoff {
        private final DepreciationWorkflowServiceGrpc.DepreciationWorkflowServiceBlockingStub stub;

        DepreciationWorkflowHandoff(ChannelRegistry channels) {
            this.stub = DepreciationWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DepreciationWorkflowService"));
        }

        @Override
        public void send(Extract row) {
            stub.cancelDepreciationWorkflow(CancelDepreciationWorkflowRequest.newBuilder()
                    .setDepreciation(Depreciation.newBuilder().setDepreciationId(row.customerId()))
                    .setDetails(CancelDepreciationWorkflowRequest.Details.newBuilder().setStep(row.message()))
                    .setDepreciationId(row.status())
                    .build());
        }
    }

    /** Passes rows to acme.banking.v1.BankAccountService. */
    static final class BankAccountHandoff implements Handoff {
        private final BankAccountServiceGrpc.BankAccountServiceBlockingStub stub;

        BankAccountHandoff(ChannelRegistry channels) {
            this.stub = BankAccountServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.BankAccountService"));
        }

        @Override
        public void send(Extract row) {
            stub.searchBankAccounts(SearchBankAccountsRequest.newBuilder()
                    .setFilter(SearchBankAccountsRequest.Filter.newBuilder().setRegion(row.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = CustomerValidationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerValidationService"));
        var reply = upstream.validateCustomer(ValidateCustomerRequest.newBuilder().setCustomerId("main-sync-customer-message").build());
        Extract row = new Extract(
                reply.getOutcome().getMessage(),
                reply.getResult().getCorrelationId(),
                reply.getCustomer().getCustomerId(),
                Text.normalize(reply.getResult().getStatus()));
        List<Handoff> chain = List.of(
                new SeatMapCalculationHandoff(channels),
                new DepreciationWorkflowHandoff(channels),
                new BankAccountHandoff(channels));
        chain.get(0).send(row);
    }
}
