package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledForecastDraftAdjuster(double step) implements ScheduledForecastDraftStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledForecastDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
