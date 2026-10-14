package com.acme.finance.regreport.validation.segment;

public record ValidationBaselineFxRateOffsetAdjuster(double weight) implements ValidationBaselineStep {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(ValidationBaseline item, double value) {
        return value + item.getFxRate() * weight;
    }
}
