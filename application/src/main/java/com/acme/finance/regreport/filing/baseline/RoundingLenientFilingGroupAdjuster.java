package com.acme.finance.regreport.filing.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientFilingGroupAdjuster(double step) implements LenientFilingGroupAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientFilingGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
