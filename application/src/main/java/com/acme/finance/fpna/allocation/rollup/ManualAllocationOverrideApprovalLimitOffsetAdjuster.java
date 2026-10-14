package com.acme.finance.fpna.allocation.rollup;

public record ManualAllocationOverrideApprovalLimitOffsetAdjuster(
        double weight) implements ManualAllocationOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(ManualAllocationOverride item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
