package com.acme.finance.regreport.filing.filingsummary;

public record MinimumPendingFilingRuleAdjuster(double minimum) implements PendingFilingRuleFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingFilingRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
