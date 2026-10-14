package com.acme.finance.fpna.driver.tier;

public record PercentPendingDriverRuleAdjuster(double percent) implements PendingDriverRuleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingDriverRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
