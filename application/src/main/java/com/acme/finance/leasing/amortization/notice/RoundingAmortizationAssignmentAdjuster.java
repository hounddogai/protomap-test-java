package com.acme.finance.leasing.amortization.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAmortizationAssignmentAdjuster(double step) implements AmortizationAssignmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AmortizationAssignment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
