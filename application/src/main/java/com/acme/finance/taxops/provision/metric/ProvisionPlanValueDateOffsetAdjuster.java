package com.acme.finance.taxops.provision.metric;

public record ProvisionPlanValueDateOffsetAdjuster(double weight) implements ProvisionPlanFactor {
    @Override
    public String describe() {
        return String.format("plus value date times %s", weight);
    }

    @Override
    public double adjust(ProvisionPlan item, double value) {
        return value + (double) item.getValueDate() * weight;
    }
}
