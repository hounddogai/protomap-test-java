package com.acme.finance.regreport.filing.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictFilingRequestAdjuster(double step) implements StrictFilingRequestAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictFilingRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
