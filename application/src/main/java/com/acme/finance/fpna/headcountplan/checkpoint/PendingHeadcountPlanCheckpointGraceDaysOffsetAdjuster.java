package com.acme.finance.fpna.headcountplan.checkpoint;

public record PendingHeadcountPlanCheckpointGraceDaysOffsetAdjuster(
        double weight) implements PendingHeadcountPlanCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(PendingHeadcountPlanCheckpoint item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
