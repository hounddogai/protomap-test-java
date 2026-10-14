package com.acme.finance.leasing.amortization.amortizationsummary;

public record AmortizationBatchDiscountOffsetAdjuster(double weight) implements AmortizationBatchAdjuster {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(AmortizationBatch item, double value) {
        return value + item.getDiscount() * weight;
    }
}
