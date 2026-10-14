package com.acme.finance.ops.creditrelay;

import com.acme.billing.v1.Invoice;
import com.acme.billing.v1.InvoiceWorkflowServiceGrpc;
import com.acme.billing.v1.ResumeInvoiceWorkflowRequest;
import com.acme.compliance.v1.GetSanctionLifecycleRequest;
import com.acme.compliance.v1.SanctionLifecycleServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ledger.v1.CloneLedgerAccountRequest;
import com.acme.ledger.v1.LedgerAccountServiceGrpc;
import com.acme.ratelimiting.v1.CloneRateLimitRequest;
import com.acme.ratelimiting.v1.RateLimit;
import com.acme.ratelimiting.v1.RateLimitServiceGrpc;
import java.util.Map;

/** Reads acme.ledger.v1.LedgerAccountService/CloneLedgerAccount and hands what it keeps to the destination of its kind. */
final class MirrorLedgerAccountId {
    private MirrorLedgerAccountId() {}

    /** What the job keeps of each CloneLedgerAccount response. */
    record Snapshot(String ledgerAccountId, String message, String status, String currencyCode) {}

    /** Where the job hands each item. */
    interface Destination {
        void push(Snapshot item);
    }

    /** Passes items to acme.ratelimiting.v1.RateLimitService. */
    static final class RateLimitDestination implements Destination {
        private final RateLimitServiceGrpc.RateLimitServiceBlockingStub stub;

        RateLimitDestination(ChannelRegistry channels) {
            this.stub = RateLimitServiceGrpc.newBlockingStub(channels.lookup("acme.ratelimiting.v1.RateLimitService"));
        }

        @Override
        public void push(Snapshot item) {
            stub.cloneRateLimit(CloneRateLimitRequest.newBuilder()
                    .setRateLimit(RateLimit.newBuilder().setName(item.status()).setDescription(item.ledgerAccountId()))
                    .build());
        }
    }

    /** Sends items to acme.billing.v1.InvoiceWorkflowService. */
    static final class InvoiceWorkflowDestination implements Destination {
        private final InvoiceWorkflowServiceGrpc.InvoiceWorkflowServiceBlockingStub stub;

        InvoiceWorkflowDestination(ChannelRegistry channels) {
            this.stub = InvoiceWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.InvoiceWorkflowService"));
        }

        @Override
        public void push(Snapshot item) {
            stub.resumeInvoiceWorkflow(ResumeInvoiceWorkflowRequest.newBuilder()
                    .setDetails(ResumeInvoiceWorkflowRequest.Details.newBuilder().setStep(item.ledgerAccountId()))
                    .setInvoice(Invoice.newBuilder().setNotes(item.status()).setNumber(item.message()))
                    .build());
        }
    }

    /** Hands items to acme.compliance.v1.SanctionLifecycleService. */
    static final class SanctionLifecycleDestination implements Destination {
        private final SanctionLifecycleServiceGrpc.SanctionLifecycleServiceBlockingStub stub;

        SanctionLifecycleDestination(ChannelRegistry channels) {
            this.stub = SanctionLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.SanctionLifecycleService"));
        }

        @Override
        public void push(Snapshot item) {
            stub.getSanctionLifecycle(GetSanctionLifecycleRequest.newBuilder()
                    .setSanctionId(item.ledgerAccountId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = LedgerAccountServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.LedgerAccountService"));
        var reply = origin.cloneLedgerAccount(CloneLedgerAccountRequest.newBuilder().setRequestId("primary-mirror-ledger-account-id").build());
        Snapshot item = new Snapshot(
                reply.getLedgerAccount().getLedgerAccountId(),
                reply.getResult().getMessage(),
                reply.getResult().getStatus(),
                reply.getLedgerAccount().getCurrencyCode());
        Map<String, Destination> registry = Map.of(
                "rate-limit", new RateLimitDestination(channels),
                "invoice-workflow", new InvoiceWorkflowDestination(channels),
                "sanction-lifecycle", new SanctionLifecycleDestination(channels));
        registry.get("rate-limit").push(item);
    }
}
