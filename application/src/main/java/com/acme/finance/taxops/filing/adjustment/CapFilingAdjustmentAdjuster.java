package com.acme.finance.taxops.filing.adjustment;

public record CapFilingAdjustmentAdjuster(double cap) implements FilingAdjustmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FilingAdjustment item, double value) {
        return Math.min(value, cap);
    }
}
