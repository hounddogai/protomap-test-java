package com.acme.finance.investor.nav.preference;

public record MinimumCappedNavGroupAdjuster(double minimum) implements CappedNavGroupModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedNavGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
