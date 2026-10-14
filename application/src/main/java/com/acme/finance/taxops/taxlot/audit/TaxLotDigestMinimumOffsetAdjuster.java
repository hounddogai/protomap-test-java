package com.acme.finance.taxops.taxlot.audit;

public record TaxLotDigestMinimumOffsetAdjuster(double weight) implements TaxLotDigestFactor {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(TaxLotDigest item, double value) {
        return value + item.getMinimum() * weight;
    }
}
