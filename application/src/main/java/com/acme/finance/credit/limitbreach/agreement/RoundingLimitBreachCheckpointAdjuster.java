package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLimitBreachCheckpointAdjuster(double step) implements LimitBreachCheckpointModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LimitBreachCheckpoint item, double value) {
        return Numbers.roundTo(value, step);
    }
}
