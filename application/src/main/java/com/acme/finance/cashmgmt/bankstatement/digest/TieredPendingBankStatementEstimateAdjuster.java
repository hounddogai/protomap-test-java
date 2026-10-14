package com.acme.finance.cashmgmt.bankstatement.digest;

import java.util.List;

public record TieredPendingBankStatementEstimateAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PendingBankStatementEstimateStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PendingBankStatementEstimate item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
