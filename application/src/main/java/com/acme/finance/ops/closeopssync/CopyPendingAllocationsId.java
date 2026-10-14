package com.acme.finance.ops.closeopssync;

import com.acme.accounting.v1.AllocationApprovalServiceGrpc;
import com.acme.accounting.v1.ListPendingAllocationsRequest;
import com.acme.expenses.v1.ReceiptApprovalServiceGrpc;
import com.acme.expenses.v1.RejectReceiptRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.helpdesk.v1.LookupTicketRequest;
import com.acme.helpdesk.v1.TicketQueryServiceGrpc;
import java.util.Map;

/** Reads acme.accounting.v1.AllocationApprovalService/ListPendingAllocations and hands what it keeps to the sink of its kind. */
final class CopyPendingAllocationsId {
    private CopyPendingAllocationsId() {}

    /** What the job keeps of each ListPendingAllocations response. */
    record Fields(String correlationId, String message, String status) {}

    /** Where the job hands each snapshot. */
    interface Sink {
        void apply(Fields snapshot);
    }

    /** Sends snapshots to acme.helpdesk.v1.TicketQueryService. */
    static final class TicketQuerySink implements Sink {
        private final TicketQueryServiceGrpc.TicketQueryServiceBlockingStub stub;

        TicketQuerySink(ChannelRegistry channels) {
            this.stub = TicketQueryServiceGrpc.newBlockingStub(channels.lookup("acme.helpdesk.v1.TicketQueryService"));
        }

        @Override
        public void apply(Fields snapshot) {
            stub.lookupTicket(LookupTicketRequest.newBuilder().setTicketId(snapshot.correlationId()).build());
        }
    }

    /** Hands snapshots to acme.expenses.v1.ReceiptApprovalService. */
    static final class ReceiptApprovalSink implements Sink {
        private final ReceiptApprovalServiceGrpc.ReceiptApprovalServiceBlockingStub stub;

        ReceiptApprovalSink(ChannelRegistry channels) {
            this.stub = ReceiptApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ReceiptApprovalService"));
        }

        @Override
        public void apply(Fields snapshot) {
            stub.rejectReceipt(RejectReceiptRequest.newBuilder()
                    .setReason(snapshot.message())
                    .setReceiptId(snapshot.status())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = AllocationApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.AllocationApprovalService"));
        var found = upstream.listPendingAllocations(ListPendingAllocationsRequest.newBuilder().setOrderBy("live-copy-pending-allocations-id").build());
        Fields snapshot = new Fields(
                found.getResult().getCorrelationId(),
                Text.normalize(found.getResult().getMessage()),
                Text.normalize(found.getResult().getStatus()));
        routeCopyPendingAllocationsId("ticket-query", snapshot, Map.of(
                "ticket-query", new TicketQuerySink(channels),
                "receipt-approval", new ReceiptApprovalSink(channels)));
    }

    /** Hands a snapshot to the sink registered for its kind. */
    static void routeCopyPendingAllocationsId(String kind, Fields snapshot, Map<String, Sink> registry) {
        Sink sink = registry.get(kind);
        if (sink == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        sink.apply(snapshot);
    }
}
