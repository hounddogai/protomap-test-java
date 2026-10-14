package com.acme.finance.leasing.amortization.amortizationdraft;

public record CapLegacyAmortizationRecordAdjuster(double cap) implements LegacyAmortizationRecordAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LegacyAmortizationRecord item, double value) {
        return Math.min(value, cap);
    }
}
