package com.acme.finance.cashmgmt.forecast.adjustment;

public record ForecastAdjustmentApprovalLimitOffsetAdjuster(double weight) implements ForecastAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(ForecastAdjustment item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
