package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCapitalCallCycleAdjuster(double step) implements CapitalCallCycleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CapitalCallCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
