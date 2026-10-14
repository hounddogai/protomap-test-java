package com.acme.finance.credit.limitbreach.agreement;

public record MinimumLimitBreachQuotaAdjuster(double minimum) implements LimitBreachQuotaFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LimitBreachQuota item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
