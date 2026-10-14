package com.acme.finance.ops.closeopssync;

import com.acme.accounting.v1.AccrualWorkflowServiceGrpc;
import com.acme.accounting.v1.StartAccrualWorkflowRequest;
import com.acme.assets.v1.ApproveDisposalRequest;
import com.acme.assets.v1.Disposal;
import com.acme.assets.v1.DisposalApprovalServiceGrpc;
import com.acme.common.v1.PageRequest;
import com.acme.dispatch.v1.BrowseDispatchOrdersRequest;
import com.acme.dispatch.v1.DispatchOrderQueryServiceGrpc;
import com.acme.expenses.v1.PauseReceiptWorkflowRequest;
import com.acme.expenses.v1.Receipt;
import com.acme.expenses.v1.ReceiptWorkflowServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.scheduling.v1.ShiftQueryServiceGrpc;
import com.acme.scheduling.v1.SummarizeShiftsRequest;
import java.util.Map;

/** Reads acme.scheduling.v1.ShiftQueryService/SummarizeShifts and hands what it keeps to the handoff of its kind. */
final class SettleShiftsId {
    private SettleShiftsId() {}

    /** What the job keeps of each SummarizeShifts response. */
    record Snapshot(String reportId, String downloadUri, String status, String correlationId) {}

    /** Where the job hands each entry. */
    interface Handoff {
        void push(Snapshot entry);
    }

    /** Hands entries to acme.assets.v1.DisposalApprovalService. */
    static final class DisposalApprovalHandoff implements Handoff {
        private final DisposalApprovalServiceGrpc.DisposalApprovalServiceBlockingStub stub;

        DisposalApprovalHandoff(ChannelRegistry channels) {
            this.stub = DisposalApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DisposalApprovalService"));
        }

        @Override
        public void push(Snapshot entry) {
            stub.approveDisposal(ApproveDisposalRequest.newBuilder()
                    .setDetails(ApproveDisposalRequest.Details.newBuilder().setComment(entry.correlationId()).setApproverEmail(entry.status()))
                    .setDisposal(Disposal.newBuilder().setSubject(entry.downloadUri()))
                    .build());
        }
    }

    /** Passes entries to acme.accounting.v1.AccrualWorkflowService. */
    static final class AccrualWorkflowHandoff implements Handoff {
        private final AccrualWorkflowServiceGrpc.AccrualWorkflowServiceBlockingStub stub;

        AccrualWorkflowHandoff(ChannelRegistry channels) {
            this.stub = AccrualWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.AccrualWorkflowService"));
        }

        @Override
        public void push(Snapshot entry) {
            stub.startAccrualWorkflow(StartAccrualWorkflowRequest.newBuilder()
                    .setAccrualId(entry.reportId())
                    .setReason(entry.correlationId())
                    .setDetails(StartAccrualWorkflowRequest.Details.newBuilder().setInitiatedBy(entry.downloadUri()))
                    .build());
        }
    }

    /** Passes entries to acme.expenses.v1.ReceiptWorkflowService. */
    static final class ReceiptWorkflowHandoff implements Handoff {
        private final ReceiptWorkflowServiceGrpc.ReceiptWorkflowServiceBlockingStub stub;

        ReceiptWorkflowHandoff(ChannelRegistry channels) {
            this.stub = ReceiptWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ReceiptWorkflowService"));
        }

        @Override
        public void push(Snapshot entry) {
            stub.pauseReceiptWorkflow(PauseReceiptWorkflowRequest.newBuilder()
                    .setReceipt(Receipt.newBuilder().setNumber(entry.reportId()))
                    .setReceiptId(entry.downloadUri())
                    .setDetails(PauseReceiptWorkflowRequest.Details.newBuilder().setInitiatedBy(entry.correlationId()))
                    .build());
        }
    }

    /** Hands entries to acme.dispatch.v1.DispatchOrderQueryService. */
    static final class DispatchOrderQueryHandoff implements Handoff {
        private final DispatchOrderQueryServiceGrpc.DispatchOrderQueryServiceBlockingStub stub;

        DispatchOrderQueryHandoff(ChannelRegistry channels) {
            this.stub = DispatchOrderQueryServiceGrpc.newBlockingStub(channels.lookup("acme.dispatch.v1.DispatchOrderQueryService"));
        }

        @Override
        public void push(Snapshot entry) {
            stub.browseDispatchOrders(BrowseDispatchOrdersRequest.newBuilder()
                    .setFilter(BrowseDispatchOrdersRequest.Filter.newBuilder().setOwnerId(entry.status()))
                    .setOrderBy(entry.reportId())
                    .setPage(PageRequest.newBuilder().setPageToken(entry.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = ShiftQueryServiceGrpc.newBlockingStub(channels.lookup("acme.scheduling.v1.ShiftQueryService"));
        var response = upstream.summarizeShifts(SummarizeShiftsRequest.newBuilder().setShiftId("default-settle-shifts-id").build());
        Snapshot entry = new Snapshot(
                response.getReportId(),
                response.getDownloadUri(),
                Text.normalize(response.getResult().getStatus()),
                response.getResult().getCorrelationId());
        routeSettleShiftsId("accrual-workflow", entry, Map.of(
                "disposal-approval", new DisposalApprovalHandoff(channels),
                "accrual-workflow", new AccrualWorkflowHandoff(channels),
                "receipt-workflow", new ReceiptWorkflowHandoff(channels),
                "dispatch-order-query", new DispatchOrderQueryHandoff(channels)));
    }

    /** Hands an entry to the handoff registered for its kind. */
    static void routeSettleShiftsId(String kind, Snapshot entry, Map<String, Handoff> registry) {
        Handoff handoff = registry.get(kind);
        if (handoff == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        handoff.push(entry);
    }
}
