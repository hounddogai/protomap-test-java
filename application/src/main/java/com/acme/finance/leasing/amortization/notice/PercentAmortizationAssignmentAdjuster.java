package com.acme.finance.leasing.amortization.notice;

public record PercentAmortizationAssignmentAdjuster(double percent) implements AmortizationAssignmentFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AmortizationAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
