package com.acme.finance.leasing.amortization.summary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingAmortizationAdjustmentAdjuster(
        double step) implements PendingAmortizationAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingAmortizationAdjustment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
