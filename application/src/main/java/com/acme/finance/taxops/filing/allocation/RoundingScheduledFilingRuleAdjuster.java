package com.acme.finance.taxops.filing.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledFilingRuleAdjuster(double step) implements ScheduledFilingRuleStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledFilingRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
