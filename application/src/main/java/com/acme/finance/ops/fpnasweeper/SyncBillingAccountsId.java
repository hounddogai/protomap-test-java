package com.acme.finance.ops.fpnasweeper;

import com.acme.billing.v1.BillingAccountQueryServiceGrpc;
import com.acme.billing.v1.CreditNoteLifecycleServiceGrpc;
import com.acme.billing.v1.FindBillingAccountsRequest;
import com.acme.billing.v1.RenewCreditNoteRequest;
import com.acme.customers.v1.AdvanceConsentRecordWorkflowRequest;
import com.acme.customers.v1.ConsentRecordWorkflowServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ledger.v1.ListPostingBatchSubscriptionsRequest;
import com.acme.ledger.v1.PostingBatchNotificationServiceGrpc;
import com.acme.treasury.v1.FxHedgeWorkflowServiceGrpc;
import com.acme.treasury.v1.SignalFxHedgeWorkflowRequest;
import java.util.Map;

/** Reads acme.billing.v1.BillingAccountQueryService/FindBillingAccounts and hands what it keeps to the writer of its kind. */
final class SyncBillingAccountsId {
    private SyncBillingAccountsId() {}

    /** What the job keeps of each FindBillingAccounts response. */
    record Row(String correlationId, String message, String status) {}

    /** Where the job hands each entry. */
    interface Writer {
        void push(Row entry);
    }

    /** Sends entries to acme.customers.v1.ConsentRecordWorkflowService. */
    static final class ConsentRecordWorkflowWriter implements Writer {
        private final ConsentRecordWorkflowServiceGrpc.ConsentRecordWorkflowServiceBlockingStub stub;

        ConsentRecordWorkflowWriter(ChannelRegistry channels) {
            this.stub = ConsentRecordWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.ConsentRecordWorkflowService"));
        }

        @Override
        public void push(Row entry) {
            stub.advanceConsentRecordWorkflow(AdvanceConsentRecordWorkflowRequest.newBuilder()
                    .setConsentRecordId(entry.status())
                    .setDetails(AdvanceConsentRecordWorkflowRequest.Details.newBuilder().setStep(entry.message()))
                    .build());
        }
    }

    /** Writes entries to acme.treasury.v1.FxHedgeWorkflowService. */
    static final class FxHedgeWorkflowWriter implements Writer {
        private final FxHedgeWorkflowServiceGrpc.FxHedgeWorkflowServiceBlockingStub stub;

        FxHedgeWorkflowWriter(ChannelRegistry channels) {
            this.stub = FxHedgeWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.FxHedgeWorkflowService"));
        }

        @Override
        public void push(Row entry) {
            stub.signalFxHedgeWorkflow(SignalFxHedgeWorkflowRequest.newBuilder()
                    .setDetails(SignalFxHedgeWorkflowRequest.Details.newBuilder().setStep(entry.correlationId()))
                    .build());
        }
    }

    /** Hands entries to acme.ledger.v1.PostingBatchNotificationService. */
    static final class PostingBatchNotificationWriter implements Writer {
        private final PostingBatchNotificationServiceGrpc.PostingBatchNotificationServiceBlockingStub stub;

        PostingBatchNotificationWriter(ChannelRegistry channels) {
            this.stub = PostingBatchNotificationServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.PostingBatchNotificationService"));
        }

        @Override
        public void push(Row entry) {
            stub.listPostingBatchSubscriptions(ListPostingBatchSubscriptionsRequest.newBuilder()
                    .setFilter(ListPostingBatchSubscriptionsRequest.Filter.newBuilder().setQuery(entry.correlationId()).setOwnerId(entry.status()).setRegion(entry.message()))
                    .build());
        }
    }

    /** Hands entries to acme.billing.v1.CreditNoteLifecycleService. */
    static final class CreditNoteLifecycleWriter implements Writer {
        private final CreditNoteLifecycleServiceGrpc.CreditNoteLifecycleServiceBlockingStub stub;

        CreditNoteLifecycleWriter(ChannelRegistry channels) {
            this.stub = CreditNoteLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.CreditNoteLifecycleService"));
        }

        @Override
        public void push(Row entry) {
            stub.renewCreditNote(RenewCreditNoteRequest.newBuilder()
                    .setReason(entry.message())
                    .setDetails(RenewCreditNoteRequest.Details.newBuilder().setReasonCode(entry.correlationId()))
                    .setCreditNoteId(entry.status())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = BillingAccountQueryServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.BillingAccountQueryService"));
        var got = origin.findBillingAccounts(FindBillingAccountsRequest.newBuilder().setOrderBy("primary-sync-billing-accounts-id").build());
        Row entry = new Row(
                got.getResult().getCorrelationId(),
                Text.normalize(got.getResult().getMessage()),
                got.getResult().getStatus());
        Map<String, Writer> registry = Map.of(
                "consent-record-workflow", new ConsentRecordWorkflowWriter(channels),
                "fx-hedge-workflow", new FxHedgeWorkflowWriter(channels),
                "posting-batch-notification", new PostingBatchNotificationWriter(channels),
                "credit-note-lifecycle", new CreditNoteLifecycleWriter(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("posting-batch-notification")) {
                continue;
            }
            registry.get(kind).push(entry);
        }
    }
}
