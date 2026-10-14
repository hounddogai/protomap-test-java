package com.acme.finance.regreport.template.summary;

public record TemplateOverrideRatioOffsetAdjuster(double weight) implements TemplateOverrideStep {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(TemplateOverride item, double value) {
        return value + item.getRatio() * weight;
    }
}
