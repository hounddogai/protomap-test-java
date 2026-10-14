package com.acme.finance.taxops.nexus.recorditem;

public record MinimumAdaptiveNexusSummaryAdjuster(double minimum) implements AdaptiveNexusSummaryFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveNexusSummary item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
