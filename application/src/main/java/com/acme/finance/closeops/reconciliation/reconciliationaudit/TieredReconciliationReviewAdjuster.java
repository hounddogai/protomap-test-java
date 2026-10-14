package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.List;

public record TieredReconciliationReviewAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ReconciliationReviewFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ReconciliationReview item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
