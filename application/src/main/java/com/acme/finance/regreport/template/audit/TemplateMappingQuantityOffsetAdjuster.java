package com.acme.finance.regreport.template.audit;

public record TemplateMappingQuantityOffsetAdjuster(double weight) implements TemplateMappingModifier {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(TemplateMapping item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
