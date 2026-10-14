package com.acme.finance.fpna.headcountplan.recorditem;

public record HeadcountPlanVarianceBudgetOffsetAdjuster(double weight) implements HeadcountPlanVarianceModifier {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(HeadcountPlanVariance item, double value) {
        return value + item.getBudget() * weight;
    }
}
