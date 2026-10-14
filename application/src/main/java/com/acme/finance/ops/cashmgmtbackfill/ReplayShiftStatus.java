package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.accounting.v1.Accrual;
import com.acme.accounting.v1.AccrualWorkflowServiceGrpc;
import com.acme.accounting.v1.PauseAccrualWorkflowRequest;
import com.acme.common.v1.PageRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.procurement.v1.PurchaseRequisitionApprovalServiceGrpc;
import com.acme.procurement.v1.SubmitPurchaseRequisitionRequest;
import com.acme.scheduling.v1.LookupShiftRequest;
import com.acme.scheduling.v1.ShiftQueryServiceGrpc;
import com.acme.travel.v1.FindTripsRequest;
import com.acme.travel.v1.TripQueryServiceGrpc;
import java.util.Map;

/** Reads acme.scheduling.v1.ShiftQueryService/LookupShift and hands what it keeps to the handoff of its kind. */
final class ReplayShiftStatus {
    private ReplayShiftStatus() {}

    /** What the job keeps of each LookupShift response. */
    record Entry(String status, String message, String correlationId) {}

    /** Where the job hands each item. */
    interface Handoff {
        void deliver(Entry item);
    }

    /** Hands items to acme.procurement.v1.PurchaseRequisitionApprovalService. */
    static final class PurchaseRequisitionApprovalHandoff implements Handoff {
        private final PurchaseRequisitionApprovalServiceGrpc.PurchaseRequisitionApprovalServiceBlockingStub stub;

        PurchaseRequisitionApprovalHandoff(ChannelRegistry channels) {
            this.stub = PurchaseRequisitionApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseRequisitionApprovalService"));
        }

        @Override
        public void deliver(Entry item) {
            stub.submitPurchaseRequisition(SubmitPurchaseRequisitionRequest.newBuilder()
                    .setDetails(SubmitPurchaseRequisitionRequest.Details.newBuilder().setComment(item.status()))
                    .build());
        }
    }

    /** Writes items to acme.accounting.v1.AccrualWorkflowService. */
    static final class AccrualWorkflowHandoff implements Handoff {
        private final AccrualWorkflowServiceGrpc.AccrualWorkflowServiceBlockingStub stub;

        AccrualWorkflowHandoff(ChannelRegistry channels) {
            this.stub = AccrualWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.AccrualWorkflowService"));
        }

        @Override
        public void deliver(Entry item) {
            stub.pauseAccrualWorkflow(PauseAccrualWorkflowRequest.newBuilder()
                    .setAccrual(Accrual.newBuilder().setNotes(item.correlationId()).setAccrualId(item.message()))
                    .build());
        }
    }

    /** Hands items to acme.travel.v1.TripQueryService. */
    static final class TripQueryHandoff implements Handoff {
        private final TripQueryServiceGrpc.TripQueryServiceBlockingStub stub;

        TripQueryHandoff(ChannelRegistry channels) {
            this.stub = TripQueryServiceGrpc.newBlockingStub(channels.lookup("acme.travel.v1.TripQueryService"));
        }

        @Override
        public void deliver(Entry item) {
            stub.findTrips(FindTripsRequest.newBuilder()
                    .setFilter(FindTripsRequest.Filter.newBuilder().setRegion(item.correlationId()).setOwnerId(item.message()))
                    .setPage(PageRequest.newBuilder().setPageToken(item.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = ShiftQueryServiceGrpc.newBlockingStub(channels.lookup("acme.scheduling.v1.ShiftQueryService"));
        var reply = origin.lookupShift(LookupShiftRequest.newBuilder().setShiftId("primary-replay-shift-status").build());
        Entry item = new Entry(
                reply.getResult().getStatus(),
                reply.getResult().getMessage(),
                Text.normalize(reply.getResult().getCorrelationId()));
        Map<String, Handoff> registry = Map.of(
                "purchase-requisition-approval", new PurchaseRequisitionApprovalHandoff(channels),
                "accrual-workflow", new AccrualWorkflowHandoff(channels),
                "trip-query", new TripQueryHandoff(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("trip-query")) {
                continue;
            }
            registry.get(kind).deliver(item);
        }
    }
}
