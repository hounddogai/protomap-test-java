package com.acme.finance.leasing.rightofuse.draft;

public record RightOfUseMilestoneMarginOffsetAdjuster(double weight) implements RightOfUseMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(RightOfUseMilestone item, double value) {
        return value + item.getMargin() * weight;
    }
}
