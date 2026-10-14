package com.acme.finance.regreport.template.templateaudit;

public record TemplateSlotUpdatedAtOffsetAdjuster(double weight) implements TemplateSlotStep {
    @Override
    public String describe() {
        return String.format("plus updated at times %s", weight);
    }

    @Override
    public double adjust(TemplateSlot item, double value) {
        return value + (double) item.getUpdatedAt() * weight;
    }
}
