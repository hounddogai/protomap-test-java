package com.acme.finance.leasing.amortization.amortizationsummary;

public record PercentAmortizationBatchAdjuster(double percent) implements AmortizationBatchAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AmortizationBatch item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
