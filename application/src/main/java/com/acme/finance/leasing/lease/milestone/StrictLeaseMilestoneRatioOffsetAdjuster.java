package com.acme.finance.leasing.lease.milestone;

public record StrictLeaseMilestoneRatioOffsetAdjuster(double weight) implements StrictLeaseMilestoneModifier {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(StrictLeaseMilestone item, double value) {
        return value + item.getRatio() * weight;
    }
}
