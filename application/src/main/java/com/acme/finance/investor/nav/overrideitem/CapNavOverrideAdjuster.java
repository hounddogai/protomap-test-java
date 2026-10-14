package com.acme.finance.investor.nav.overrideitem;

public record CapNavOverrideAdjuster(double cap) implements NavOverrideFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NavOverride item, double value) {
        return Math.min(value, cap);
    }
}
