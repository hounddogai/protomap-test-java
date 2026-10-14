package com.acme.finance.regreport.filing.rule;

public record PercentFilingRuleAdjuster(double percent) implements FilingRuleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FilingRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
