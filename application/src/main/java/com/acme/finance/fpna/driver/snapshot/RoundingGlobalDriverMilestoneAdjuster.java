package com.acme.finance.fpna.driver.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalDriverMilestoneAdjuster(double step) implements GlobalDriverMilestoneStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalDriverMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
