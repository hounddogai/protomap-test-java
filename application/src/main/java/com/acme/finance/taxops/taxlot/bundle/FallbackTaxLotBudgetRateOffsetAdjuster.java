package com.acme.finance.taxops.taxlot.bundle;

public record FallbackTaxLotBudgetRateOffsetAdjuster(double weight) implements FallbackTaxLotBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(FallbackTaxLotBudget item, double value) {
        return value + item.getRate() * weight;
    }
}
