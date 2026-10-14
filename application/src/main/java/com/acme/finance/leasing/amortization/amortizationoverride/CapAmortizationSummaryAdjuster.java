package com.acme.finance.leasing.amortization.amortizationoverride;

public record CapAmortizationSummaryAdjuster(double cap) implements AmortizationSummaryStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AmortizationSummary item, double value) {
        return Math.min(value, cap);
    }
}
