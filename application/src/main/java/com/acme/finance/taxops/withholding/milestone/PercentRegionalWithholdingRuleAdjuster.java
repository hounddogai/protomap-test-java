package com.acme.finance.taxops.withholding.milestone;

public record PercentRegionalWithholdingRuleAdjuster(double percent) implements RegionalWithholdingRuleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalWithholdingRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
