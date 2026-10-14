package com.acme.finance.fpna.driver.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDriverOverrideAdjuster(double step) implements DriverOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DriverOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
