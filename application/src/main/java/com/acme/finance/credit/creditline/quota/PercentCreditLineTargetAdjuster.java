package com.acme.finance.credit.creditline.quota;

public record PercentCreditLineTargetAdjuster(double percent) implements CreditLineTargetStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CreditLineTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
