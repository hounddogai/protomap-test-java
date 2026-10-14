package com.acme.finance.fpna.headcountplan.checkpoint;

public record CapPendingHeadcountPlanCheckpointAdjuster(double cap) implements PendingHeadcountPlanCheckpointAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PendingHeadcountPlanCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
