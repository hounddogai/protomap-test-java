package com.acme.finance.taxops.taxlot.audit;

public record CapTaxLotDigestAdjuster(double cap) implements TaxLotDigestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxLotDigest item, double value) {
        return Math.min(value, cap);
    }
}
