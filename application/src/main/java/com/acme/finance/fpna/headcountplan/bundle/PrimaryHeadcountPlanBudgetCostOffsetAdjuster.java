package com.acme.finance.fpna.headcountplan.bundle;

public record PrimaryHeadcountPlanBudgetCostOffsetAdjuster(
        double weight) implements PrimaryHeadcountPlanBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(PrimaryHeadcountPlanBudget item, double value) {
        return value + item.getCost() * weight;
    }
}
