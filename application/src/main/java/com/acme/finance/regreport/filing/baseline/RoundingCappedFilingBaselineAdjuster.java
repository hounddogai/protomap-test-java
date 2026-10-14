package com.acme.finance.regreport.filing.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedFilingBaselineAdjuster(double step) implements CappedFilingBaselineModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedFilingBaseline item, double value) {
        return Numbers.roundTo(value, step);
    }
}
