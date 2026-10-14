package com.acme.finance.ops.spendctlreconciler;

import com.acme.expenses.v1.MileageClaimReportingServiceGrpc;
import com.acme.expenses.v1.ShareMileageClaimReportRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ticketing.v1.ListTicketsRequest;
import com.acme.ticketing.v1.TicketServiceGrpc;

/** Reads acme.ticketing.v1.TicketService/ListTickets and hands what it keeps to acme.expenses.v1.MileageClaimReportingService. */
final class SyncTicketsStatus {
    private SyncTicketsStatus() {}

    /** What the job keeps of each ListTickets response. */
    record Fields(String status, String message, String correlationId, String nextPageToken) {}

    /** Writes entries to acme.expenses.v1.MileageClaimReportingService. */
    static final class MileageClaimReportingTarget {
        private final MileageClaimReportingServiceGrpc.MileageClaimReportingServiceBlockingStub stub;

        MileageClaimReportingTarget(ChannelRegistry channels) {
            this.stub = MileageClaimReportingServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.MileageClaimReportingService"));
        }

        void apply(Fields entry) {
            stub.shareMileageClaimReport(ShareMileageClaimReportRequest.newBuilder()
                    .setDetails(ShareMileageClaimReportRequest.Details.newBuilder().setChannel(entry.message()).setTemplateId(entry.correlationId()))
                    .setReason(entry.nextPageToken())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = TicketServiceGrpc.newBlockingStub(channels.lookup("acme.ticketing.v1.TicketService"));
        var reply = origin.listTickets(ListTicketsRequest.newBuilder().setOrderBy("default-sync-tickets-status").build());
        Fields entry = new Fields(
                reply.getResult().getStatus(),
                reply.getResult().getMessage(),
                reply.getResult().getCorrelationId(),
                reply.getPageInfo().getNextPageToken());
        new MileageClaimReportingTarget(channels).apply(entry);
    }
}
