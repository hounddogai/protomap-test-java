package com.acme.finance.leasing.amortization.amortizationcycle;

public record CapAmortizationSegmentAdjuster(double cap) implements AmortizationSegmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AmortizationSegment item, double value) {
        return Math.min(value, cap);
    }
}
