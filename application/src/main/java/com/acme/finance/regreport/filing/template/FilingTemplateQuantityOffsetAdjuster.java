package com.acme.finance.regreport.filing.template;

public record FilingTemplateQuantityOffsetAdjuster(double weight) implements FilingTemplateFactor {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(FilingTemplate item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
