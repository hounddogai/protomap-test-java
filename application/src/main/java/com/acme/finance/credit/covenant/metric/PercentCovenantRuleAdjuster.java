package com.acme.finance.credit.covenant.metric;

public record PercentCovenantRuleAdjuster(double percent) implements CovenantRuleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CovenantRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
