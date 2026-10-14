package com.acme.finance.leasing.renewal.forecast;

public record ManualRenewalForecastPriorityOffsetAdjuster(double weight) implements ManualRenewalForecastAdjuster {
    @Override
    public String describe() {
        return String.format("plus priority times %s", weight);
    }

    @Override
    public double adjust(ManualRenewalForecast item, double value) {
        return value + (double) item.getPriority() * weight;
    }
}
