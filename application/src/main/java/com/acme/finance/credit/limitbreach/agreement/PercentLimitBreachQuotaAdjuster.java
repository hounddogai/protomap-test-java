package com.acme.finance.credit.limitbreach.agreement;

public record PercentLimitBreachQuotaAdjuster(double percent) implements LimitBreachQuotaFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LimitBreachQuota item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
