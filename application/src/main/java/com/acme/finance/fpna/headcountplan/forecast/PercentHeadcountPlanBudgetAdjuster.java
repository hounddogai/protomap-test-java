package com.acme.finance.fpna.headcountplan.forecast;

public record PercentHeadcountPlanBudgetAdjuster(double percent) implements HeadcountPlanBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(HeadcountPlanBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
