package com.acme.finance.fpna.driver.forecast;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDriverBatchAdjuster(double step) implements DriverBatchStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DriverBatch item, double value) {
        return Numbers.roundTo(value, step);
    }
}
