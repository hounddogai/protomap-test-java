package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalReconciliationOverrideAdjuster(
        double step) implements SeasonalReconciliationOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalReconciliationOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
