package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryFilingExceptionAdjuster(double step) implements PrimaryFilingExceptionAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryFilingException item, double value) {
        return Numbers.roundTo(value, step);
    }
}
