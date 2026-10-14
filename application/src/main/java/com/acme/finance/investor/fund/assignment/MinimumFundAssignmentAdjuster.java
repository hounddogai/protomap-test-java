package com.acme.finance.investor.fund.assignment;

public record MinimumFundAssignmentAdjuster(double minimum) implements FundAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FundAssignment item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
