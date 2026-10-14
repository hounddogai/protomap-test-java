package com.acme.finance.leasing.renewal.exception;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRenewalExceptionAdjuster(double step) implements RenewalExceptionStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RenewalException item, double value) {
        return Numbers.roundTo(value, step);
    }
}
