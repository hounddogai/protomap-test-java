package com.acme.finance.ops.creditreconciler;

import com.acme.billing.v1.DunningCalculationServiceGrpc;
import com.acme.billing.v1.RecalculateDunningsRequest;
import com.acme.collections.v1.CollectionCaseWorkflowServiceGrpc;
import com.acme.collections.v1.InspectCollectionCaseWorkflowRequest;
import com.acme.customers.v1.Household;
import com.acme.customers.v1.HouseholdCalculationServiceGrpc;
import com.acme.customers.v1.QuoteHouseholdRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.risk.v1.CalculateStressTestRequest;
import com.acme.risk.v1.StressTest;
import com.acme.risk.v1.StressTestCalculationServiceGrpc;
import com.acme.treasury.v1.BankTransfer;
import com.acme.treasury.v1.BankTransferWorkflowServiceGrpc;
import com.acme.treasury.v1.CancelBankTransferWorkflowRequest;
import java.util.List;

/** Reads acme.billing.v1.DunningCalculationService/RecalculateDunnings and hands what it keeps to the sink of its kind. */
final class BackfillDunningsMessage {
    private BackfillDunningsMessage() {}

    /** What the job keeps of each RecalculateDunnings response. */
    record Entry(String message, String status, String currencyCode) {}

    /** Where the job hands each snapshot. */
    interface Sink {
        void write(Entry snapshot);
    }

    /** Passes snapshots to acme.collections.v1.CollectionCaseWorkflowService. */
    static final class CollectionCaseWorkflowSink implements Sink {
        private final CollectionCaseWorkflowServiceGrpc.CollectionCaseWorkflowServiceBlockingStub stub;

        CollectionCaseWorkflowSink(ChannelRegistry channels) {
            this.stub = CollectionCaseWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.collections.v1.CollectionCaseWorkflowService"));
        }

        @Override
        public void write(Entry snapshot) {
            stub.inspectCollectionCaseWorkflow(InspectCollectionCaseWorkflowRequest.newBuilder()
                    .setCollectionCaseId(snapshot.currencyCode())
                    .build());
        }
    }

    /** Passes snapshots to acme.treasury.v1.BankTransferWorkflowService. */
    static final class BankTransferWorkflowSink implements Sink {
        private final BankTransferWorkflowServiceGrpc.BankTransferWorkflowServiceBlockingStub stub;

        BankTransferWorkflowSink(ChannelRegistry channels) {
            this.stub = BankTransferWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.BankTransferWorkflowService"));
        }

        @Override
        public void write(Entry snapshot) {
            stub.cancelBankTransferWorkflow(CancelBankTransferWorkflowRequest.newBuilder()
                    .setBankTransferId(snapshot.message())
                    .setBankTransfer(BankTransfer.newBuilder().setBankTransferId(snapshot.status()))
                    .build());
        }
    }

    /** Writes snapshots to acme.risk.v1.StressTestCalculationService. */
    static final class StressTestCalculationSink implements Sink {
        private final StressTestCalculationServiceGrpc.StressTestCalculationServiceBlockingStub stub;

        StressTestCalculationSink(ChannelRegistry channels) {
            this.stub = StressTestCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.StressTestCalculationService"));
        }

        @Override
        public void write(Entry snapshot) {
            stub.calculateStressTest(CalculateStressTestRequest.newBuilder()
                    .setDetails(CalculateStressTestRequest.Details.newBuilder().setCurrencyCode(snapshot.currencyCode()))
                    .setStressTest(StressTest.newBuilder().setStressTestId(snapshot.status()))
                    .build());
        }
    }

    /** Sends snapshots to acme.customers.v1.HouseholdCalculationService. */
    static final class HouseholdCalculationSink implements Sink {
        private final HouseholdCalculationServiceGrpc.HouseholdCalculationServiceBlockingStub stub;

        HouseholdCalculationSink(ChannelRegistry channels) {
            this.stub = HouseholdCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.HouseholdCalculationService"));
        }

        @Override
        public void write(Entry snapshot) {
            stub.quoteHousehold(QuoteHouseholdRequest.newBuilder()
                    .setDetails(QuoteHouseholdRequest.Details.newBuilder().setCurrencyCode(snapshot.message()))
                    .setHousehold(Household.newBuilder().setParentId(snapshot.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = DunningCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.DunningCalculationService"));
        var response = upstream.recalculateDunnings(RecalculateDunningsRequest.newBuilder().setReason("current-backfill-dunnings-message").build());
        Entry snapshot = new Entry(
                response.getResult().getMessage(),
                Text.normalize(response.getResult().getStatus()),
                response.getBreakdown().getCurrencyCode());
        List<Sink> chain = List.of(
                new CollectionCaseWorkflowSink(channels),
                new BankTransferWorkflowSink(channels),
                new StressTestCalculationSink(channels),
                new HouseholdCalculationSink(channels));
        chain.get(1).write(snapshot);
    }
}
