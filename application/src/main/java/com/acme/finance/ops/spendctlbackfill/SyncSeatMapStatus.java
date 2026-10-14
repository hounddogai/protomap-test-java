package com.acme.finance.ops.spendctlbackfill;

import com.acme.billing.v1.CountInvoicesRequest;
import com.acme.billing.v1.InvoiceQueryServiceGrpc;
import com.acme.common.v1.PageRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.helpdesk.v1.ListTicketsRequest;
import com.acme.helpdesk.v1.TicketServiceGrpc;
import com.acme.lending.v1.Loan;
import com.acme.lending.v1.LoanApprovalServiceGrpc;
import com.acme.lending.v1.RejectLoanRequest;
import com.acme.seating.v1.GetSeatMapRequest;
import com.acme.seating.v1.SeatMapServiceGrpc;
import java.util.Map;

/** Reads acme.seating.v1.SeatMapService/GetSeatMap and hands what it keeps to the destination of its kind. */
final class SyncSeatMapStatus {
    private SyncSeatMapStatus() {}

    /** What the job keeps of each GetSeatMap response. */
    record Fields(String status, String correlationId, String name, String parentId) {}

    /** Where the job hands each snapshot. */
    interface Destination {
        void write(Fields snapshot);
    }

    /** Sends snapshots to acme.billing.v1.InvoiceQueryService. */
    static final class InvoiceQueryDestination implements Destination {
        private final InvoiceQueryServiceGrpc.InvoiceQueryServiceBlockingStub stub;

        InvoiceQueryDestination(ChannelRegistry channels) {
            this.stub = InvoiceQueryServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.InvoiceQueryService"));
        }

        @Override
        public void write(Fields snapshot) {
            stub.countInvoices(CountInvoicesRequest.newBuilder()
                    .setFilter(CountInvoicesRequest.Filter.newBuilder().setRegion(snapshot.status()).setQuery(snapshot.correlationId()))
                    .setPage(PageRequest.newBuilder().setPageToken(snapshot.parentId()))
                    .build());
        }
    }

    /** Sends snapshots to acme.helpdesk.v1.TicketService. */
    static final class TicketDestination implements Destination {
        private final TicketServiceGrpc.TicketServiceBlockingStub stub;

        TicketDestination(ChannelRegistry channels) {
            this.stub = TicketServiceGrpc.newBlockingStub(channels.lookup("acme.helpdesk.v1.TicketService"));
        }

        @Override
        public void write(Fields snapshot) {
            stub.listTickets(ListTicketsRequest.newBuilder()
                    .setFilter(ListTicketsRequest.Filter.newBuilder().setQuery(snapshot.parentId()).setRegion(snapshot.correlationId()).setOwnerId(snapshot.name()))
                    .build());
        }
    }

    /** Sends snapshots to acme.lending.v1.LoanApprovalService. */
    static final class LoanApprovalDestination implements Destination {
        private final LoanApprovalServiceGrpc.LoanApprovalServiceBlockingStub stub;

        LoanApprovalDestination(ChannelRegistry channels) {
            this.stub = LoanApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.LoanApprovalService"));
        }

        @Override
        public void write(Fields snapshot) {
            stub.rejectLoan(RejectLoanRequest.newBuilder()
                    .setDetails(RejectLoanRequest.Details.newBuilder().setComment(snapshot.status()))
                    .setLoan(Loan.newBuilder().setLoanId(snapshot.name()))
                    .setReason(snapshot.parentId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = SeatMapServiceGrpc.newBlockingStub(channels.lookup("acme.seating.v1.SeatMapService"));
        var got = upstream.getSeatMap(GetSeatMapRequest.newBuilder().setSeatMapId("live-sync-seat-map-status").build());
        Fields snapshot = new Fields(
                Text.normalize(got.getResult().getStatus()),
                got.getResult().getCorrelationId(),
                got.getSeatMap().getName(),
                Text.normalize(got.getSeatMap().getParentId()));
        Map<String, Destination> registry = Map.of(
                "invoice-query", new InvoiceQueryDestination(channels),
                "ticket", new TicketDestination(channels),
                "loan-approval", new LoanApprovalDestination(channels));
        registry.get("loan-approval").write(snapshot);
    }
}
