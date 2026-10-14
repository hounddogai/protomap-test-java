package com.acme.finance.taxops.provision.exception;

public record RegionalProvisionExceptionBudgetOffsetAdjuster(
        double weight) implements RegionalProvisionExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(RegionalProvisionException item, double value) {
        return value + item.getBudget() * weight;
    }
}
