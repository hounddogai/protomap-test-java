package com.acme.finance.closeops.elimination.preference;

public record PercentEliminationAssignmentAdjuster(double percent) implements EliminationAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(EliminationAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
