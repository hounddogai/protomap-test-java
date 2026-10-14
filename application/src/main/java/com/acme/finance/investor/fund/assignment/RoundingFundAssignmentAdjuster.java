package com.acme.finance.investor.fund.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFundAssignmentAdjuster(double step) implements FundAssignmentAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FundAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
