package com.acme.finance.regreport.filing.score;

public record FilingAssignmentMaximumOffsetAdjuster(double weight) implements FilingAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("plus maximum times %s", weight);
    }

    @Override
    public double adjust(FilingAssignment item, double value) {
        return value + item.getMaximum() * weight;
    }
}
