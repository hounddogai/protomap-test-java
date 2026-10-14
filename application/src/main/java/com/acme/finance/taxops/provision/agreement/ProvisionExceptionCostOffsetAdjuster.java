package com.acme.finance.taxops.provision.agreement;

public record ProvisionExceptionCostOffsetAdjuster(double weight) implements ProvisionExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(ProvisionException item, double value) {
        return value + item.getCost() * weight;
    }
}
