package com.acme.finance.revrec.deferral.review;

public record TieredDeferralRollupMinimumOffsetAdjuster(double weight) implements TieredDeferralRollupStep {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(TieredDeferralRollup item, double value) {
        return value + item.getMinimum() * weight;
    }
}
