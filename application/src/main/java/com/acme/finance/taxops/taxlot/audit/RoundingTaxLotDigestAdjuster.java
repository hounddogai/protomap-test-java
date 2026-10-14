package com.acme.finance.taxops.taxlot.audit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTaxLotDigestAdjuster(double step) implements TaxLotDigestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TaxLotDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
