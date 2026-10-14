package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDriverWindowAdjuster(double step) implements DriverWindowStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DriverWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
