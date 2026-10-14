package com.acme.finance.ops.spendctlreconciler;

import com.acme.collections.v1.CollectionCaseQueryServiceGrpc;
import com.acme.collections.v1.CountCollectionCasesRequest;
import com.acme.configuration.v1.ConfigSetCalculationServiceGrpc;
import com.acme.configuration.v1.ExplainConfigSetCalculationRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.suppliers.v1.LintSupplierRatingsRequest;
import com.acme.suppliers.v1.SupplierRating;
import com.acme.suppliers.v1.SupplierRatingValidationServiceGrpc;

/** Reads acme.configuration.v1.ConfigSetCalculationService/ExplainConfigSetCalculation and hands what it keeps to the target of its kind. */
final class CopyConfigSetCalculationMessage {
    private CopyConfigSetCalculationMessage() {}

    /** What the job keeps of each ExplainConfigSetCalculation response. */
    record Fields(String message, String status, String resultStatus) {}

    /** Where the job hands each item. */
    interface Target {
        void apply(Fields item);
    }

    /** Sends items to acme.collections.v1.CollectionCaseQueryService. */
    static final class CollectionCaseQueryTarget implements Target {
        private final CollectionCaseQueryServiceGrpc.CollectionCaseQueryServiceBlockingStub stub;

        CollectionCaseQueryTarget(ChannelRegistry channels) {
            this.stub = CollectionCaseQueryServiceGrpc.newBlockingStub(channels.lookup("acme.collections.v1.CollectionCaseQueryService"));
        }

        @Override
        public void apply(Fields item) {
            stub.countCollectionCases(CountCollectionCasesRequest.newBuilder()
                    .setFilter(CountCollectionCasesRequest.Filter.newBuilder().setRegion(item.message()))
                    .setOrderBy(item.resultStatus())
                    .build());
        }
    }

    /** Hands items to acme.suppliers.v1.SupplierRatingValidationService. */
    static final class SupplierRatingValidationTarget implements Target {
        private final SupplierRatingValidationServiceGrpc.SupplierRatingValidationServiceBlockingStub stub;

        SupplierRatingValidationTarget(ChannelRegistry channels) {
            this.stub = SupplierRatingValidationServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierRatingValidationService"));
        }

        @Override
        public void apply(Fields item) {
            stub.lintSupplierRatings(LintSupplierRatingsRequest.newBuilder()
                    .setDetails(LintSupplierRatingsRequest.Details.newBuilder().setLocale(item.resultStatus()))
                    .setReason(item.status())
                    .setSupplierRating(SupplierRating.newBuilder().setNotes(item.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = ConfigSetCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.configuration.v1.ConfigSetCalculationService"));
        var reply = source.explainConfigSetCalculation(ExplainConfigSetCalculationRequest.newBuilder().setConfigSetId("current-copy-config-set-calculation-message").build());
        Fields item = new Fields(
                reply.getOutcome().getMessage(),
                reply.getOutcome().getStatus(),
                reply.getResult().getStatus());
        routeCopyConfigSetCalculationMessage("supplier-rating-validation", item, channels);
    }

    /** Hands an item to the target of its kind. */
    static void routeCopyConfigSetCalculationMessage(String kind, Fields item, ChannelRegistry channels) {
        Target target = null;
        switch (kind) {
            case "collection-case-query" -> target = new CollectionCaseQueryTarget(channels);
            case "supplier-rating-validation" -> target = new SupplierRatingValidationTarget(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        target.apply(item);
    }
}
