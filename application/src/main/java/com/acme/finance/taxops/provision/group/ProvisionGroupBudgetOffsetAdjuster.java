package com.acme.finance.taxops.provision.group;

public record ProvisionGroupBudgetOffsetAdjuster(double weight) implements ProvisionGroupAdjuster {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(ProvisionGroup item, double value) {
        return value + item.getBudget() * weight;
    }
}
