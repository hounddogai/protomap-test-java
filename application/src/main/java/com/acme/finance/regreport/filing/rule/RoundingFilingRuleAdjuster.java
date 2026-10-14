package com.acme.finance.regreport.filing.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFilingRuleAdjuster(double step) implements FilingRuleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FilingRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
