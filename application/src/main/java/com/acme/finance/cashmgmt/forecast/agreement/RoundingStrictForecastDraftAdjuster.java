package com.acme.finance.cashmgmt.forecast.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictForecastDraftAdjuster(double step) implements StrictForecastDraftAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictForecastDraft item, double value) {
        return Numbers.roundTo(value, step);
    }
}
