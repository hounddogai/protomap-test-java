package com.acme.finance.ops.investorauditor;

import com.acme.audit.v1.AuditEventNotificationServiceGrpc;
import com.acme.audit.v1.NotifyAuditEventWatchersRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.procurement.v1.ApproveRfqRequest;
import com.acme.procurement.v1.RfqApprovalServiceGrpc;
import com.acme.ticketing.v1.ListTicketsRequest;
import com.acme.ticketing.v1.TicketServiceGrpc;
import com.acme.webbff.v1.PageCompositionQueryServiceGrpc;
import com.acme.webbff.v1.SuggestPageCompositionsRequest;
import java.util.Map;

/** Reads acme.audit.v1.AuditEventNotificationService/NotifyAuditEventWatchers and hands what it keeps to the writer of its kind. */
final class BackfillAuditEventWatchersMessage {
    private BackfillAuditEventWatchersMessage() {}

    /** What the job keeps of each NotifyAuditEventWatchers response. */
    record Entry(String message, String referenceId) {}

    /** Where the job hands each item. */
    interface Writer {
        void forward(Entry item);
    }

    /** Hands items to acme.procurement.v1.RfqApprovalService. */
    static final class RfqApprovalWriter implements Writer {
        private final RfqApprovalServiceGrpc.RfqApprovalServiceBlockingStub stub;

        RfqApprovalWriter(ChannelRegistry channels) {
            this.stub = RfqApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.RfqApprovalService"));
        }

        @Override
        public void forward(Entry item) {
            stub.approveRfq(ApproveRfqRequest.newBuilder()
                    .setDetails(ApproveRfqRequest.Details.newBuilder().setApproverEmail(item.referenceId()))
                    .build());
        }
    }

    /** Writes items to acme.webbff.v1.PageCompositionQueryService. */
    static final class PageCompositionQueryWriter implements Writer {
        private final PageCompositionQueryServiceGrpc.PageCompositionQueryServiceBlockingStub stub;

        PageCompositionQueryWriter(ChannelRegistry channels) {
            this.stub = PageCompositionQueryServiceGrpc.newBlockingStub(channels.lookup("acme.webbff.v1.PageCompositionQueryService"));
        }

        @Override
        public void forward(Entry item) {
            stub.suggestPageCompositions(SuggestPageCompositionsRequest.newBuilder()
                    .setOrderBy(item.message())
                    .setFilter(SuggestPageCompositionsRequest.Filter.newBuilder().setRegion(item.referenceId()))
                    .build());
        }
    }

    /** Passes items to acme.ticketing.v1.TicketService. */
    static final class TicketWriter implements Writer {
        private final TicketServiceGrpc.TicketServiceBlockingStub stub;

        TicketWriter(ChannelRegistry channels) {
            this.stub = TicketServiceGrpc.newBlockingStub(channels.lookup("acme.ticketing.v1.TicketService"));
        }

        @Override
        public void forward(Entry item) {
            stub.listTickets(ListTicketsRequest.newBuilder()
                    .setFilter(ListTicketsRequest.Filter.newBuilder().setQuery(item.message()).setRegion(item.referenceId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = AuditEventNotificationServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditEventNotificationService"));
        var got = reader.notifyAuditEventWatchers(NotifyAuditEventWatchersRequest.newBuilder().setAuditEventId("default-backfill-audit-event-watchers-message").build());
        Entry item = new Entry(got.getOutcome().getMessage(), got.getOutcome().getReferenceId());
        Map<String, Writer> registry = Map.of(
                "rfq-approval", new RfqApprovalWriter(channels),
                "page-composition-query", new PageCompositionQueryWriter(channels),
                "ticket", new TicketWriter(channels));
        registry.get("ticket").forward(item);
    }
}
