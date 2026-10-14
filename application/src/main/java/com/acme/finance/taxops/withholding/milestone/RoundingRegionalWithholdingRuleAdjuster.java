package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalWithholdingRuleAdjuster(double step) implements RegionalWithholdingRuleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalWithholdingRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
