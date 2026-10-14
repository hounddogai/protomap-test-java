package com.acme.finance.regreport.statutoryreturn.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStatutoryReturnRuleAdjuster(double step) implements StatutoryReturnRuleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StatutoryReturnRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
