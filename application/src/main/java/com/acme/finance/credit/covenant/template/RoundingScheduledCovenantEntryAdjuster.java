package com.acme.finance.credit.covenant.template;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledCovenantEntryAdjuster(double step) implements ScheduledCovenantEntryFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledCovenantEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
