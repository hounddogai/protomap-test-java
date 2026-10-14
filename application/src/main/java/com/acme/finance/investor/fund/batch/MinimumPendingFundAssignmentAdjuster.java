package com.acme.finance.investor.fund.batch;

public record MinimumPendingFundAssignmentAdjuster(double minimum) implements PendingFundAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(PendingFundAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
