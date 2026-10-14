package com.acme.finance.fpna.driver.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictDriverWindowAdjuster(double step) implements StrictDriverWindowFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictDriverWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
