package com.acme.finance.leasing.renewal.claim;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRenewalEntryAdjuster(double step) implements RenewalEntryStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RenewalEntry item, double value) {
        return Numbers.roundTo(value, step);
    }
}
