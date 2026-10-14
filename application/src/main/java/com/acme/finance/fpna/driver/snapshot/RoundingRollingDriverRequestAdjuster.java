package com.acme.finance.fpna.driver.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingDriverRequestAdjuster(double step) implements RollingDriverRequestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingDriverRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
