package com.acme.finance.closeops.accrual.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveAccrualEntryAdjuster(double step) implements AdaptiveAccrualEntryModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveAccrualEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
