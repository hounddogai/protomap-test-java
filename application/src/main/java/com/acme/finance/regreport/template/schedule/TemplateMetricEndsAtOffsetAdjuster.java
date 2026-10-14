package com.acme.finance.regreport.template.schedule;

public record TemplateMetricEndsAtOffsetAdjuster(double weight) implements TemplateMetricStep {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(TemplateMetric item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
