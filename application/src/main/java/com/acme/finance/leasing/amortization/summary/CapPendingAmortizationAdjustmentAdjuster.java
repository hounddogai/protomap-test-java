package com.acme.finance.leasing.amortization.summary;

public record CapPendingAmortizationAdjustmentAdjuster(double cap) implements PendingAmortizationAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingAmortizationAdjustment item, double value) {
        return Math.min(value, cap);
    }
}
