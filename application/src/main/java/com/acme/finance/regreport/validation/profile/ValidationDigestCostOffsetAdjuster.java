package com.acme.finance.regreport.validation.profile;

public record ValidationDigestCostOffsetAdjuster(double weight) implements ValidationDigestAdjuster {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(ValidationDigest item, double value) {
        return value + item.getCost() * weight;
    }
}
