package com.acme.finance.credit.covenant.template;

public record PercentCovenantAssignmentAdjuster(double percent) implements CovenantAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CovenantAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
