package com.acme.finance.regreport.filing.filingsummary;

public record CapPendingFilingRuleAdjuster(double cap) implements PendingFilingRuleFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingFilingRule item, double value) {
        return Math.min(value, cap);
    }
}
