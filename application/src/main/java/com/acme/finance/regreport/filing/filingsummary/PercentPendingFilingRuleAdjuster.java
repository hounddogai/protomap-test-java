package com.acme.finance.regreport.filing.filingsummary;

public record PercentPendingFilingRuleAdjuster(double percent) implements PendingFilingRuleFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingFilingRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
