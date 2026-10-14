package com.acme.finance.cashmgmt.forecast.forecastsegment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualForecastDraftAdjuster(double step) implements ManualForecastDraftFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualForecastDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
