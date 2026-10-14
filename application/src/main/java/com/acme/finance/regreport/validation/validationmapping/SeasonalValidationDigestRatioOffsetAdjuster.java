package com.acme.finance.regreport.validation.validationmapping;

public record SeasonalValidationDigestRatioOffsetAdjuster(double weight) implements SeasonalValidationDigestFactor {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(SeasonalValidationDigest item, double value) {
        return value + item.getRatio() * weight;
    }
}
