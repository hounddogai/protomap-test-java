package com.acme.finance.regreport.filing.quota;

public record FilingPlanAmountOffsetAdjuster(double weight) implements FilingPlanFactor {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(FilingPlan item, double value) {
        return value + item.getAmount() * weight;
    }
}
