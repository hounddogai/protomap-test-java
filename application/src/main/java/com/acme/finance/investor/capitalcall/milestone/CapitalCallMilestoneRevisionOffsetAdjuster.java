package com.acme.finance.investor.capitalcall.milestone;

public record CapitalCallMilestoneRevisionOffsetAdjuster(double weight) implements CapitalCallMilestoneFactor {
    @Override
    public String describe() {
        return String.format("plus revision times %s", weight);
    }

    @Override
    public double adjust(CapitalCallMilestone item, double value) {
        return value + (double) item.getRevision() * weight;
    }
}
