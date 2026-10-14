package com.acme.finance.regreport.validation.digest;

public record LegacyValidationDigestMinimumOffsetAdjuster(double weight) implements LegacyValidationDigestStep {
    @Override
    public String describe() {
        return String.format("plus minimum times %s", weight);
    }

    @Override
    public double adjust(LegacyValidationDigest item, double value) {
        return value + item.getMinimum() * weight;
    }
}
