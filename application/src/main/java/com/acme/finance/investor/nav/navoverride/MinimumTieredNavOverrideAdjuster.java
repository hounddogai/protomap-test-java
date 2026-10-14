package com.acme.finance.investor.nav.navoverride;

public record MinimumTieredNavOverrideAdjuster(double minimum) implements TieredNavOverrideFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TieredNavOverride item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
