package com.acme.finance.credit.limitbreach.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLimitBreachSlotAdjuster(double step) implements LimitBreachSlotAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LimitBreachSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
