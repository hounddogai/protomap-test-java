package com.acme.finance.leasing.amortization.reservation;

public record AmortizationEstimateAmountOffsetAdjuster(double weight) implements AmortizationEstimateFactor {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(AmortizationEstimate item, double value) {
        return value + item.getAmount() * weight;
    }
}
