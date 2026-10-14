package com.acme.finance.fpna.driver.proposal;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredDriverWindowAdjuster(double step) implements TieredDriverWindowStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredDriverWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
