package com.acme.finance.spendctl.spendlimit.window;

public record SpendLimitForecastBatchSizeOffsetAdjuster(double weight) implements SpendLimitForecastStep {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(SpendLimitForecast item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
