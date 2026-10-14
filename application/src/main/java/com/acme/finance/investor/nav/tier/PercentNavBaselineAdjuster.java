package com.acme.finance.investor.nav.tier;

public record PercentNavBaselineAdjuster(double percent) implements NavBaselineModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(NavBaseline item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
