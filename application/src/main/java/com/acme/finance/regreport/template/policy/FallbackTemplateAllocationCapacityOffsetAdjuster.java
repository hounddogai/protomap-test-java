package com.acme.finance.regreport.template.policy;

public record FallbackTemplateAllocationCapacityOffsetAdjuster(
        double weight) implements FallbackTemplateAllocationFactor {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(FallbackTemplateAllocation item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
