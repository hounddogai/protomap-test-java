package com.acme.finance.leasing.amortization.amortizationoverride;

public record AmortizationSummaryAmountOffsetAdjuster(double weight) implements AmortizationSummaryStep {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(AmortizationSummary item, double value) {
        return value + item.getAmount() * weight;
    }
}
