package com.acme.finance.ops.creditrelay;

import com.acme.boxoffice.v1.BoxOfficeSaleServiceGrpc;
import com.acme.boxoffice.v1.CreateBoxOfficeSaleRequest;
import com.acme.collections.v1.CloneCollectionCaseRequest;
import com.acme.collections.v1.CollectionCase;
import com.acme.collections.v1.CollectionCaseServiceGrpc;
import com.acme.expenses.v1.ExpensePolicySyncServiceGrpc;
import com.acme.expenses.v1.ResolveExpensePolicyConflictRequest;
import com.acme.finance.platform.ChannelRegistry;
import java.util.Map;

/** Reads acme.boxoffice.v1.BoxOfficeSaleService/CreateBoxOfficeSale and hands what it keeps to the destination of its kind. */
final class MirrorBoxOfficeSaleNumber {
    private MirrorBoxOfficeSaleNumber() {}

    /** What the job keeps of each CreateBoxOfficeSale response. */
    record Fields(String number, String status, String boxOfficeSaleId) {}

    /** Where the job hands each item. */
    interface Destination {
        void forward(Fields item);
    }

    /** Hands items to acme.expenses.v1.ExpensePolicySyncService. */
    static final class ExpensePolicySyncDestination implements Destination {
        private final ExpensePolicySyncServiceGrpc.ExpensePolicySyncServiceBlockingStub stub;

        ExpensePolicySyncDestination(ChannelRegistry channels) {
            this.stub = ExpensePolicySyncServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpensePolicySyncService"));
        }

        @Override
        public void forward(Fields item) {
            stub.resolveExpensePolicyConflict(ResolveExpensePolicyConflictRequest.newBuilder()
                    .setDetails(ResolveExpensePolicyConflictRequest.Details.newBuilder().setResolution(item.status()))
                    .build());
        }
    }

    /** Passes items to acme.collections.v1.CollectionCaseService. */
    static final class CollectionCaseDestination implements Destination {
        private final CollectionCaseServiceGrpc.CollectionCaseServiceBlockingStub stub;

        CollectionCaseDestination(ChannelRegistry channels) {
            this.stub = CollectionCaseServiceGrpc.newBlockingStub(channels.lookup("acme.collections.v1.CollectionCaseService"));
        }

        @Override
        public void forward(Fields item) {
            stub.cloneCollectionCase(CloneCollectionCaseRequest.newBuilder()
                    .setCollectionCase(CollectionCase.newBuilder().setCollectionCaseId(item.number()).setSubject(item.status()))
                    .setRequestId(item.boxOfficeSaleId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = BoxOfficeSaleServiceGrpc.newBlockingStub(channels.lookup("acme.boxoffice.v1.BoxOfficeSaleService"));
        var found = origin.createBoxOfficeSale(CreateBoxOfficeSaleRequest.newBuilder().setRequestId("nightly-mirror-box-office-sale-number").build());
        Fields item = new Fields(
                found.getBoxOfficeSale().getNumber(),
                found.getResult().getStatus(),
                found.getBoxOfficeSale().getBoxOfficeSaleId());
        Map<String, Destination> registry = Map.of(
                "expense-policy-sync", new ExpensePolicySyncDestination(channels),
                "collection-case", new CollectionCaseDestination(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("collection-case")) {
                continue;
            }
            registry.get(kind).forward(item);
        }
    }
}
