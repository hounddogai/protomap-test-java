package com.acme.finance.regreport.filing.score;

public record MinimumFilingAssignmentAdjuster(double minimum) implements FilingAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
