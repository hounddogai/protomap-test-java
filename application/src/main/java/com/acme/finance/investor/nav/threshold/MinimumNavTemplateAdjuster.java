package com.acme.finance.investor.nav.threshold;

public record MinimumNavTemplateAdjuster(double minimum) implements NavTemplateAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(NavTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
