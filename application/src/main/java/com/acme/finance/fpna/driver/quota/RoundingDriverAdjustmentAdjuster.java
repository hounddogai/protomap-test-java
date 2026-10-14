package com.acme.finance.fpna.driver.quota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDriverAdjustmentAdjuster(double step) implements DriverAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DriverAdjustment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
