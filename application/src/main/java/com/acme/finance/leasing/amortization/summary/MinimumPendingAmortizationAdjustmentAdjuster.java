package com.acme.finance.leasing.amortization.summary;

public record MinimumPendingAmortizationAdjustmentAdjuster(
        double minimum) implements PendingAmortizationAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingAmortizationAdjustment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
