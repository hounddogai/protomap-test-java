package com.acme.finance.spendctl.policybreach.manualbreachwindow;

public record LegacyPolicyBreachWindowRetriesOffsetAdjuster(double weight) implements LegacyPolicyBreachWindowAdjuster {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(LegacyPolicyBreachWindow item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
