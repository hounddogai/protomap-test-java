package com.acme.finance.taxops.withholding.reservation;

public record SeasonalWithholdingMilestoneAttemptsOffsetAdjuster(
        double weight) implements SeasonalWithholdingMilestoneStep {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(SeasonalWithholdingMilestone item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
