package com.acme.finance.leasing.amortization.template;

public record ScheduledAmortizationAssignmentGraceDaysOffsetAdjuster(
        double weight) implements ScheduledAmortizationAssignmentModifier {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(ScheduledAmortizationAssignment item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
