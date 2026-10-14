package com.acme.finance.leasing.amortization.template;

public record CapScheduledAmortizationAssignmentAdjuster(
        double cap) implements ScheduledAmortizationAssignmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ScheduledAmortizationAssignment item, double value) {
        return Math.min(value, cap);
    }
}
