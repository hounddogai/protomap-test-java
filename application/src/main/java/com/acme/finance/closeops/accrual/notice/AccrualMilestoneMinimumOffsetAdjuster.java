package com.acme.finance.closeops.accrual.notice;

public record AccrualMilestoneMinimumOffsetAdjuster(double weight) implements AccrualMilestoneModifier {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(AccrualMilestone item, double value) {
        return value + item.getMinimum() * weight;
    }
}
