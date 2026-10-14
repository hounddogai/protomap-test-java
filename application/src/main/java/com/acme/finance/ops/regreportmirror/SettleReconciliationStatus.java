package com.acme.finance.ops.regreportmirror;

import com.acme.accounting.v1.ReconciliationLifecycleServiceGrpc;
import com.acme.accounting.v1.TerminateReconciliationRequest;
import com.acme.collections.v1.CollectionCaseQueryServiceGrpc;
import com.acme.collections.v1.SuggestCollectionCasesRequest;
import com.acme.common.v1.PageRequest;
import com.acme.fanportal.v1.BrowseFanSessionsRequest;
import com.acme.fanportal.v1.FanSessionQueryServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.procurement.v1.CheckPurchaseRequisitionEligibilityRequest;
import com.acme.procurement.v1.PurchaseRequisitionValidationServiceGrpc;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.accounting.v1.ReconciliationLifecycleService/TerminateReconciliation and hands what it keeps to the destination of its kind. */
final class SettleReconciliationStatus {
    private SettleReconciliationStatus() {}

    /** What the job keeps of each TerminateReconciliation response. */
    record Fields(String status, String reconciliationId, String subject) {}

    /** Where the job hands each snapshot. */
    interface Destination {
        void send(Fields snapshot);
    }

    /** Passes snapshots to acme.procurement.v1.PurchaseRequisitionValidationService. */
    static final class PurchaseRequisitionValidationDestination implements Destination {
        private final PurchaseRequisitionValidationServiceGrpc.PurchaseRequisitionValidationServiceBlockingStub stub;

        PurchaseRequisitionValidationDestination(ChannelRegistry channels) {
            this.stub = PurchaseRequisitionValidationServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseRequisitionValidationService"));
        }

        @Override
        public void send(Fields snapshot) {
            stub.checkPurchaseRequisitionEligibility(CheckPurchaseRequisitionEligibilityRequest.newBuilder()
                    .setPurchaseRequisitionId(snapshot.status())
                    .build());
        }
    }

    /** Sends snapshots to acme.fanportal.v1.FanSessionQueryService. */
    static final class FanSessionQueryDestination implements Destination {
        private final FanSessionQueryServiceGrpc.FanSessionQueryServiceBlockingStub stub;

        FanSessionQueryDestination(ChannelRegistry channels) {
            this.stub = FanSessionQueryServiceGrpc.newBlockingStub(channels.lookup("acme.fanportal.v1.FanSessionQueryService"));
        }

        @Override
        public void send(Fields snapshot) {
            stub.browseFanSessions(BrowseFanSessionsRequest.newBuilder()
                    .setOrderBy(snapshot.reconciliationId())
                    .setPage(PageRequest.newBuilder().setPageToken(snapshot.subject()))
                    .setFilter(BrowseFanSessionsRequest.Filter.newBuilder().setRegion(snapshot.status()))
                    .build());
        }
    }

    /** Sends snapshots to acme.collections.v1.CollectionCaseQueryService. */
    static final class CollectionCaseQueryDestination implements Destination {
        private final CollectionCaseQueryServiceGrpc.CollectionCaseQueryServiceBlockingStub stub;

        CollectionCaseQueryDestination(ChannelRegistry channels) {
            this.stub = CollectionCaseQueryServiceGrpc.newBlockingStub(channels.lookup("acme.collections.v1.CollectionCaseQueryService"));
        }

        @Override
        public void send(Fields snapshot) {
            stub.suggestCollectionCases(SuggestCollectionCasesRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(snapshot.reconciliationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = ReconciliationLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.ReconciliationLifecycleService"));
        var found = source.terminateReconciliation(TerminateReconciliationRequest.newBuilder().setReason("main-settle-reconciliation-status").build());
        Fields snapshot = new Fields(
                found.getOutcome().getStatus(),
                found.getReconciliation().getReconciliationId(),
                found.getReconciliation().getSubject());
        Map<String, Supplier<Destination>> factories = Map.of(
                "purchase-requisition-validation", () -> new PurchaseRequisitionValidationDestination(channels),
                "fan-session-query", () -> new FanSessionQueryDestination(channels),
                "collection-case-query", () -> new CollectionCaseQueryDestination(channels));
        factories.get("collection-case-query").get().send(snapshot);
    }
}
