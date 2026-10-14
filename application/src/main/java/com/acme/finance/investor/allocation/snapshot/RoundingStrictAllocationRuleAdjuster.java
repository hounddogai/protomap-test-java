package com.acme.finance.investor.allocation.snapshot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictAllocationRuleAdjuster(double step) implements StrictAllocationRuleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictAllocationRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
