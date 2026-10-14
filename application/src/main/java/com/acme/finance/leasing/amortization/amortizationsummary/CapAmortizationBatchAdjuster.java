package com.acme.finance.leasing.amortization.amortizationsummary;

public record CapAmortizationBatchAdjuster(double cap) implements AmortizationBatchAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AmortizationBatch item, double value) {
        return Math.min(value, cap);
    }
}
