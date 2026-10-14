package com.acme.finance.regreport.filing.quota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFilingGroupAdjuster(double step) implements FilingGroupFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FilingGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
