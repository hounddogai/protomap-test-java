package com.acme.finance.cashmgmt.forecast.bundle;

public record MinimumForecastNoticeAdjuster(double minimum) implements ForecastNoticeFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ForecastNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
