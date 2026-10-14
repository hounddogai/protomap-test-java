package com.acme.finance.ops.creditreconciler;

import com.acme.billing.v1.BrowseInvoicesRequest;
import com.acme.billing.v1.DunningLifecycleServiceGrpc;
import com.acme.billing.v1.InvoiceQueryServiceGrpc;
import com.acme.billing.v1.TerminateDunningRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;

/** Reads acme.billing.v1.DunningLifecycleService/TerminateDunning and hands what it keeps to acme.billing.v1.InvoiceQueryService. */
final class PropagateDunningId {
    private PropagateDunningId() {}

    /** What the job keeps of each TerminateDunning response. */
    record Entry(String correlationId, String subject, String status, String resultStatus) {}

    /** Writes snapshots to acme.billing.v1.InvoiceQueryService. */
    static final class InvoiceQueryHandoff {
        private final InvoiceQueryServiceGrpc.InvoiceQueryServiceBlockingStub stub;

        InvoiceQueryHandoff(ChannelRegistry channels) {
            this.stub = InvoiceQueryServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.InvoiceQueryService"));
        }

        void send(Entry snapshot) {
            stub.browseInvoices(BrowseInvoicesRequest.newBuilder()
                    .setOrderBy(snapshot.correlationId())
                    .setFilter(BrowseInvoicesRequest.Filter.newBuilder().setRegion(snapshot.resultStatus()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = DunningLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.DunningLifecycleService"));
        var reply = upstream.terminateDunning(TerminateDunningRequest.newBuilder().setReason("current-propagate-dunning-id").build());
        Entry snapshot = new Entry(
                reply.getResult().getCorrelationId(),
                reply.getDunning().getSubject(),
                reply.getOutcome().getStatus(),
                Text.normalize(reply.getResult().getStatus()));
        new InvoiceQueryHandoff(channels).send(snapshot);
    }
}
