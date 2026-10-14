package com.acme.finance.investor.allocation.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalAllocationRuleAdjuster(double step) implements RegionalAllocationRuleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalAllocationRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
