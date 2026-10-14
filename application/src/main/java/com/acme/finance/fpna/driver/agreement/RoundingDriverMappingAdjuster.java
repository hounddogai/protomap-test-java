package com.acme.finance.fpna.driver.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDriverMappingAdjuster(double step) implements DriverMappingStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DriverMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
