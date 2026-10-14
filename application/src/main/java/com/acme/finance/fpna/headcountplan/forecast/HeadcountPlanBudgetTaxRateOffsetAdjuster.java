package com.acme.finance.fpna.headcountplan.forecast;

public record HeadcountPlanBudgetTaxRateOffsetAdjuster(double weight) implements HeadcountPlanBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(HeadcountPlanBudget item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
