package com.acme.finance.fpna.headcountplan.forecast;

public record CapHeadcountPlanBudgetAdjuster(double cap) implements HeadcountPlanBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(HeadcountPlanBudget item, double value) {
        return Math.min(value, cap);
    }
}
