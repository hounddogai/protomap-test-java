package com.acme.finance.revrec.standaloneprice.pricetarget;

public record PendingStandalonePriceMetricBudgetOffsetAdjuster(
        double weight) implements PendingStandalonePriceMetricAdjuster {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(PendingStandalonePriceMetric item, double value) {
        return value + item.getBudget() * weight;
    }
}
