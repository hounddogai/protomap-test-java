package com.acme.finance.regreport.statutoryreturn.assignment;

public record PercentStatutoryReturnAssignmentAdjuster(double percent) implements StatutoryReturnAssignmentStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StatutoryReturnAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
