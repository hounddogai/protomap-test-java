package com.acme.finance.revrec.deferral.rollup;

public record FallbackDeferralRollupRatioOffsetAdjuster(double weight) implements FallbackDeferralRollupAdjuster {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(FallbackDeferralRollup item, double value) {
        return value + item.getRatio() * weight;
    }
}
