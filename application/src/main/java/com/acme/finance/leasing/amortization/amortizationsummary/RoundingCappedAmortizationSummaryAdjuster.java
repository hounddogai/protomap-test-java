package com.acme.finance.leasing.amortization.amortizationsummary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedAmortizationSummaryAdjuster(double step) implements CappedAmortizationSummaryFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedAmortizationSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
