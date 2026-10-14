package com.acme.finance.investor.nav.review;

public record PercentNavBundleAdjuster(double percent) implements NavBundleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(NavBundle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
