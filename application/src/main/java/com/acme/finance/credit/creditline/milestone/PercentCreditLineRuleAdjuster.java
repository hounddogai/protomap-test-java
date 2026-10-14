package com.acme.finance.credit.creditline.milestone;

public record PercentCreditLineRuleAdjuster(double percent) implements CreditLineRuleAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CreditLineRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
