package com.acme.finance.leasing.amortization.template;

public record PercentScheduledAmortizationAssignmentAdjuster(
        double percent) implements ScheduledAmortizationAssignmentModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ScheduledAmortizationAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
