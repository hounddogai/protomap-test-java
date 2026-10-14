package com.acme.finance.fpna.headcountplan.planbundle;

public record CapPrimaryHeadcountPlanCheckpointAdjuster(double cap) implements PrimaryHeadcountPlanCheckpointStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryHeadcountPlanCheckpoint item, double value) {
        return Math.min(value, cap);
    }
}
