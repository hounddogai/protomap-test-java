package com.acme.finance.taxops.taxreturn.metric;

public record TaxReturnBatchAmountOffsetAdjuster(double weight) implements TaxReturnBatchStep {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(TaxReturnBatch item, double value) {
        return value + item.getAmount() * weight;
    }
}
