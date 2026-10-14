package com.acme.finance.cashmgmt.forecast.draft;

public record ForecastGroupDiscountOffsetAdjuster(double weight) implements ForecastGroupAdjuster {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(ForecastGroup item, double value) {
        return value + item.getDiscount() * weight;
    }
}
