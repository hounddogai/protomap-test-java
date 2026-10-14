package com.acme.finance.regreport.statutoryreturn.metric;

public record StatutoryReturnPlanCostOffsetAdjuster(double weight) implements StatutoryReturnPlanModifier {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(StatutoryReturnPlan item, double value) {
        return value + item.getCost() * weight;
    }
}
