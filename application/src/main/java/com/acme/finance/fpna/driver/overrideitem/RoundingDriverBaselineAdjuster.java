package com.acme.finance.fpna.driver.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDriverBaselineAdjuster(double step) implements DriverBaselineFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DriverBaseline item, double value) {
        return Numbers.roundTo(value, step);
    }
}
