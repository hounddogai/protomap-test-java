package com.acme.finance.cashmgmt.sweep.policy;

public record SweepTierApprovalLimitOffsetAdjuster(double weight) implements SweepTierAdjuster {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(SweepTier item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
