package com.acme.finance.credit.covenant.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCovenantRuleAdjuster(double step) implements CovenantRuleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CovenantRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
