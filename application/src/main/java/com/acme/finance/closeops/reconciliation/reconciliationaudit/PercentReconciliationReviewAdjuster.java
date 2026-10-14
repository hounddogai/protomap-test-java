package com.acme.finance.closeops.reconciliation.reconciliationaudit;

public record PercentReconciliationReviewAdjuster(double percent) implements ReconciliationReviewFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReconciliationReview item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
