package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxReturnDigestAdjuster(double step) implements TaxReturnDigestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxReturnDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
