package com.acme.finance.cashmgmt.forecast.agreement;

public record MinimumStrictForecastDraftAdjuster(double minimum) implements StrictForecastDraftAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StrictForecastDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
