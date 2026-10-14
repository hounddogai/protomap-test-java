package com.acme.finance.investor.nav.overrideitem;

public record PercentNavOverrideAdjuster(double percent) implements NavOverrideFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(NavOverride item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
