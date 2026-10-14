package com.acme.finance.leasing.amortization.exception;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientAmortizationSummaryAdjuster(double step) implements LenientAmortizationSummaryStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientAmortizationSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
