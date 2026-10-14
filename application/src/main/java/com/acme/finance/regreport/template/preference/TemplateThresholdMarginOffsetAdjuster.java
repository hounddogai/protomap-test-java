package com.acme.finance.regreport.template.preference;

public record TemplateThresholdMarginOffsetAdjuster(double weight) implements TemplateThresholdFactor {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(TemplateThreshold item, double value) {
        return value + item.getMargin() * weight;
    }
}
