package com.acme.finance.ops.leasingpublisher;

import com.acme.expenses.v1.ExpensePolicyCalculationServiceGrpc;
import com.acme.expenses.v1.QuoteExpensePolicyRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ledger.v1.GetPostingBatchVersionRequest;
import com.acme.ledger.v1.PostingBatchHistoryServiceGrpc;
import com.acme.sponsorships.v1.CloneSponsorRequest;
import com.acme.sponsorships.v1.Sponsor;
import com.acme.sponsorships.v1.SponsorServiceGrpc;

/** Reads acme.expenses.v1.ExpensePolicyCalculationService/QuoteExpensePolicy and hands what it keeps to the sink of its kind. */
final class SyncExpensePolicyId {
    private SyncExpensePolicyId() {}

    /** What the job keeps of each QuoteExpensePolicy response. */
    record Fields(String expensePolicyId, String correlationId, String message) {}

    /** Hands each item on, after noting it. */
    abstract static class Sink {
        final void write(Fields item) {
            System.out.println("handing off " + item.expensePolicyId());
            perform(item);
        }

        protected abstract void perform(Fields item);
    }

    /** Hands items to acme.sponsorships.v1.SponsorService. */
    static final class SponsorSink extends Sink {
        private final SponsorServiceGrpc.SponsorServiceBlockingStub stub;

        SponsorSink(ChannelRegistry channels) {
            this.stub = SponsorServiceGrpc.newBlockingStub(channels.lookup("acme.sponsorships.v1.SponsorService"));
        }

        @Override
        protected void perform(Fields item) {
            stub.cloneSponsor(CloneSponsorRequest.newBuilder()
                    .setRequestId(item.expensePolicyId())
                    .setSponsor(Sponsor.newBuilder().setSponsorId(item.message()))
                    .build());
        }
    }

    /** Sends items to acme.ledger.v1.PostingBatchHistoryService. */
    static final class PostingBatchHistorySink extends Sink {
        private final PostingBatchHistoryServiceGrpc.PostingBatchHistoryServiceBlockingStub stub;

        PostingBatchHistorySink(ChannelRegistry channels) {
            this.stub = PostingBatchHistoryServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.PostingBatchHistoryService"));
        }

        @Override
        protected void perform(Fields item) {
            stub.getPostingBatchVersion(GetPostingBatchVersionRequest.newBuilder()
                    .setPostingBatchId(item.message())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = ExpensePolicyCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpensePolicyCalculationService"));
        var reply = upstream.quoteExpensePolicy(QuoteExpensePolicyRequest.newBuilder().setReason("default-sync-expense-policy-id").build());
        Fields item = new Fields(
                reply.getExpensePolicy().getExpensePolicyId(),
                reply.getResult().getCorrelationId(),
                reply.getResult().getMessage());
        Sink sink = new PostingBatchHistorySink(channels);
        sink.write(item);
    }
}
