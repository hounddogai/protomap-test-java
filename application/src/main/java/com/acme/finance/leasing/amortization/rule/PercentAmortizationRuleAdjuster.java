package com.acme.finance.leasing.amortization.rule;

public record PercentAmortizationRuleAdjuster(double percent) implements AmortizationRuleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AmortizationRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
