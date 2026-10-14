package com.acme.finance.fpna.driver.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDriverEstimateAdjuster(double step) implements DriverEstimateStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DriverEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
