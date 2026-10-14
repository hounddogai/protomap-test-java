package com.acme.finance.fpna.driver.summary;

public record GlobalDriverExceptionFxRateOffsetAdjuster(double weight) implements GlobalDriverExceptionModifier {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(GlobalDriverException item, double value) {
        return value + item.getFxRate() * weight;
    }
}
