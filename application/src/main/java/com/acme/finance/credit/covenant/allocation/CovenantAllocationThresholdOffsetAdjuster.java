package com.acme.finance.credit.covenant.allocation;

public record CovenantAllocationThresholdOffsetAdjuster(double weight) implements CovenantAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("plus threshold times %s", weight);
    }

    @Override
    public double adjust(CovenantAllocation item, double value) {
        return value + item.getThreshold() * weight;
    }
}
