package com.acme.finance.taxops.filing.allocation;

public record PercentScheduledFilingRuleAdjuster(double percent) implements ScheduledFilingRuleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledFilingRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
