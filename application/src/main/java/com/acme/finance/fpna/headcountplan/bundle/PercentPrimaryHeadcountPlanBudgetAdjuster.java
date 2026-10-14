package com.acme.finance.fpna.headcountplan.bundle;

public record PercentPrimaryHeadcountPlanBudgetAdjuster(double percent) implements PrimaryHeadcountPlanBudgetAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryHeadcountPlanBudget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
