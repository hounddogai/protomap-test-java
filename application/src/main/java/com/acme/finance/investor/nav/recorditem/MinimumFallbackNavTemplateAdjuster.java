package com.acme.finance.investor.nav.recorditem;

public record MinimumFallbackNavTemplateAdjuster(double minimum) implements FallbackNavTemplateModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackNavTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
