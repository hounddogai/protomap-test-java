package com.acme.finance.investor.fund.assignment;

public record PercentFundAssignmentAdjuster(double percent) implements FundAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FundAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
