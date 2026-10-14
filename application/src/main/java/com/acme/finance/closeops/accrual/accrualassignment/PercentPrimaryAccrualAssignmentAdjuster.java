package com.acme.finance.closeops.accrual.accrualassignment;

public record PercentPrimaryAccrualAssignmentAdjuster(double percent) implements PrimaryAccrualAssignmentStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryAccrualAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
