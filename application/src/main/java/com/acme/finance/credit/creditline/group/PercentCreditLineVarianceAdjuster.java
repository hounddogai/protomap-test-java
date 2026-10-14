package com.acme.finance.credit.creditline.group;

public record PercentCreditLineVarianceAdjuster(double percent) implements CreditLineVarianceAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CreditLineVariance item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
