package com.acme.finance.leasing.amortization.summary;

public record PercentPendingAmortizationAdjustmentAdjuster(
        double percent) implements PendingAmortizationAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingAmortizationAdjustment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
