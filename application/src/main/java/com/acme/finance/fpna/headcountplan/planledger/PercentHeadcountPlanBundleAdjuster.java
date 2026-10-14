package com.acme.finance.fpna.headcountplan.planledger;

public record PercentHeadcountPlanBundleAdjuster(double percent) implements HeadcountPlanBundleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(HeadcountPlanBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
