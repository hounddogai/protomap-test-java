package com.acme.finance.cashmgmt.forecast.draft;

public record MinimumForecastDraftAdjuster(double minimum) implements ForecastDraftModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ForecastDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
