package com.acme.finance.investor.capitalcall.forecast;

public record CapitalCallMetricVersionOffsetAdjuster(double weight) implements CapitalCallMetricModifier {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(CapitalCallMetric item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
