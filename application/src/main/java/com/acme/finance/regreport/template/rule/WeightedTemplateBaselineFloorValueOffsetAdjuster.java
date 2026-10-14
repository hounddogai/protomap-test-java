package com.acme.finance.regreport.template.rule;

public record WeightedTemplateBaselineFloorValueOffsetAdjuster(
        double weight) implements WeightedTemplateBaselineAdjuster {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(WeightedTemplateBaseline item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
