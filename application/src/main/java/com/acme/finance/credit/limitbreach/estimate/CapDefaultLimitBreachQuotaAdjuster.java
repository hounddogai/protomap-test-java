package com.acme.finance.credit.limitbreach.estimate;

public record CapDefaultLimitBreachQuotaAdjuster(double cap) implements DefaultLimitBreachQuotaModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultLimitBreachQuota item, double value) {
        return Math.min(value, cap);
    }
}
