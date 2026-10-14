package com.acme.finance.investor.nav.navoverride;

public record PercentTieredNavOverrideAdjuster(double percent) implements TieredNavOverrideFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TieredNavOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
