package com.acme.finance.cashmgmt.forecast.bundle;

public record ForecastNoticeMarginOffsetAdjuster(double weight) implements ForecastNoticeFactor {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(ForecastNotice item, double value) {
        return value + item.getMargin() * weight;
    }
}
