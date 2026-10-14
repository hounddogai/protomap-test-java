package com.acme.finance.leasing.amortization.exception;

public record LenientAmortizationSummaryMinimumOffsetAdjuster(double weight) implements LenientAmortizationSummaryStep {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(LenientAmortizationSummary item, double value) {
        return value + item.getMinimum() * weight;
    }
}
