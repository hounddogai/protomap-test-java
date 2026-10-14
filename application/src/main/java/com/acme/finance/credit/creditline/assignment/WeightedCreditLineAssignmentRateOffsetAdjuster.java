package com.acme.finance.credit.creditline.assignment;

public record WeightedCreditLineAssignmentRateOffsetAdjuster(
        double weight) implements WeightedCreditLineAssignmentStep {
    @Override
    public String describe() {
        return String.format("plus rate times %s", weight);
    }

    @Override
    public double adjust(WeightedCreditLineAssignment item, double value) {
        return value + item.getRate() * weight;
    }
}
