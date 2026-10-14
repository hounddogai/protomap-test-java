package com.acme.finance.revrec.standaloneprice.adjustment;

public record ManualStandalonePriceRuleQuantityOffsetAdjuster(
        double weight) implements ManualStandalonePriceRuleAdjuster {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(ManualStandalonePriceRule item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
