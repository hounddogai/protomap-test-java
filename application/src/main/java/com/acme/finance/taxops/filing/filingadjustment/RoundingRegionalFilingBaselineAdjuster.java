package com.acme.finance.taxops.filing.filingadjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalFilingBaselineAdjuster(double step) implements RegionalFilingBaselineAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalFilingBaseline item, double value) {
        return Numbers.roundTo(value, step);
    }
}
