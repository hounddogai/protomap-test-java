package com.acme.finance.taxops.taxlot.audit;

public record MinimumTaxLotDigestAdjuster(double minimum) implements TaxLotDigestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TaxLotDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
