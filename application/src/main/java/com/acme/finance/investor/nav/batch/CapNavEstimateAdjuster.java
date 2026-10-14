package com.acme.finance.investor.nav.batch;

public record CapNavEstimateAdjuster(double cap) implements NavEstimateModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NavEstimate item, double value) {
        return Math.min(value, cap);
    }
}
