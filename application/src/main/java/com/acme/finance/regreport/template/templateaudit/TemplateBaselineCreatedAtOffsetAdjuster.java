package com.acme.finance.regreport.template.templateaudit;

public record TemplateBaselineCreatedAtOffsetAdjuster(double weight) implements TemplateBaselineStep {
    @Override
    public String describe() {
        return String.format("plus created at times %s", weight);
    }

    @Override
    public double adjust(TemplateBaseline item, double value) {
        return value + (double) item.getCreatedAt() * weight;
    }
}
