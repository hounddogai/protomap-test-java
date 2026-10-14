package com.acme.finance.investor.nav.navcheckpoint;

public record PercentNavMappingAdjuster(double percent) implements NavMappingModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(NavMapping item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
