package com.acme.finance.leasing.amortization.cycle;

public record CapStrictAmortizationRecordAdjuster(double cap) implements StrictAmortizationRecordFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictAmortizationRecord item, double value) {
        return Math.min(value, cap);
    }
}
