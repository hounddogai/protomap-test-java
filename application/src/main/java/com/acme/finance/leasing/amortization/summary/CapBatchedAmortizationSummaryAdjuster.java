package com.acme.finance.leasing.amortization.summary;

public record CapBatchedAmortizationSummaryAdjuster(double cap) implements BatchedAmortizationSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedAmortizationSummary item, double value) {
        return Math.min(value, cap);
    }
}
