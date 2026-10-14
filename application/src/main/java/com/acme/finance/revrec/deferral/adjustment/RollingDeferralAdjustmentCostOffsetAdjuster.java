package com.acme.finance.revrec.deferral.adjustment;

public record RollingDeferralAdjustmentCostOffsetAdjuster(double weight) implements RollingDeferralAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(RollingDeferralAdjustment item, double value) {
        return value + item.getCost() * weight;
    }
}
