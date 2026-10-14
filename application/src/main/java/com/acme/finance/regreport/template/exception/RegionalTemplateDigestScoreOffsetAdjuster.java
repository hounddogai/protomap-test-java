package com.acme.finance.regreport.template.exception;

public record RegionalTemplateDigestScoreOffsetAdjuster(double weight) implements RegionalTemplateDigestFactor {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(RegionalTemplateDigest item, double value) {
        return value + item.getScore() * weight;
    }
}
