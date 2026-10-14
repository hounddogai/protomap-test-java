package com.acme.finance.taxops.taxreturn.metric;

public record TaxReturnDigestFloorValueOffsetAdjuster(double weight) implements TaxReturnDigestFactor {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(TaxReturnDigest item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
