package com.acme.finance.leasing.amortization.amortizationsummary;

public record CappedAmortizationSummaryVersionOffsetAdjuster(double weight) implements CappedAmortizationSummaryFactor {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(CappedAmortizationSummary item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
