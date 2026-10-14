package com.acme.finance.leasing.rightofuse.plan;

public record PercentCappedRightOfUsePlanAdjuster(double percent) implements CappedRightOfUsePlanFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedRightOfUsePlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
