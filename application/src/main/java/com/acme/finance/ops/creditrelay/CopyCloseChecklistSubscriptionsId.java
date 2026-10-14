package com.acme.finance.ops.creditrelay;

import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.CloseChecklistNotificationServiceGrpc;
import com.acme.financeportal.v1.ListCloseChecklistSubscriptionsRequest;
import com.acme.licensing.v1.SoftwareLicenseQueryServiceGrpc;
import com.acme.licensing.v1.SummarizeSoftwareLicensesRequest;

/** Reads acme.financeportal.v1.CloseChecklistNotificationService/ListCloseChecklistSubscriptions and hands what it keeps to acme.licensing.v1.SoftwareLicenseQueryService. */
final class CopyCloseChecklistSubscriptionsId {
    private CopyCloseChecklistSubscriptionsId() {}

    /** What the job keeps of each ListCloseChecklistSubscriptions response. */
    record Row(String correlationId, String nextPageToken) {}

    /** Writes snapshots to acme.licensing.v1.SoftwareLicenseQueryService. */
    static final class SoftwareLicenseQueryTarget {
        private final SoftwareLicenseQueryServiceGrpc.SoftwareLicenseQueryServiceBlockingStub stub;

        SoftwareLicenseQueryTarget(ChannelRegistry channels) {
            this.stub = SoftwareLicenseQueryServiceGrpc.newBlockingStub(channels.lookup("acme.licensing.v1.SoftwareLicenseQueryService"));
        }

        void send(Row snapshot) {
            stub.summarizeSoftwareLicenses(SummarizeSoftwareLicensesRequest.newBuilder()
                    .setSoftwareLicenseId(snapshot.nextPageToken())
                    .setDetails(SummarizeSoftwareLicensesRequest.Details.newBuilder().setCron(snapshot.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = CloseChecklistNotificationServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.CloseChecklistNotificationService"));
        var reply = upstream.listCloseChecklistSubscriptions(ListCloseChecklistSubscriptionsRequest.newBuilder().setOrderBy("primary-copy-close-checklist-subscriptions-id").build());
        Row snapshot = new Row(reply.getResult().getCorrelationId(), reply.getPageInfo().getNextPageToken());
        new SoftwareLicenseQueryTarget(channels).send(snapshot);
    }
}
