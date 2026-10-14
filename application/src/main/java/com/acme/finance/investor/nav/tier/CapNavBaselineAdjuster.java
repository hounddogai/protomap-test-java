package com.acme.finance.investor.nav.tier;

public record CapNavBaselineAdjuster(double cap) implements NavBaselineModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NavBaseline item, double value) {
        return Math.min(value, cap);
    }
}
