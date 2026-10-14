package com.acme.finance.regreport.filing.filingsummary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingFilingRuleAdjuster(double step) implements PendingFilingRuleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingFilingRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
