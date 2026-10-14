package com.acme.finance.leasing.renewal.draft;

public record RegionalRenewalAssignmentGraceDaysOffsetAdjuster(
        double weight) implements RegionalRenewalAssignmentFactor {
    @Override
    public String describe() {
        return String.format("plus grace days times %s", weight);
    }

    @Override
    public double adjust(RegionalRenewalAssignment item, double value) {
        return value + (double) item.getGraceDays() * weight;
    }
}
