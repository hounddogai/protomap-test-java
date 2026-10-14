package com.acme.finance.revrec.deferral.adjustment;

public record PercentRollingDeferralAdjustmentAdjuster(double percent) implements RollingDeferralAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingDeferralAdjustment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
