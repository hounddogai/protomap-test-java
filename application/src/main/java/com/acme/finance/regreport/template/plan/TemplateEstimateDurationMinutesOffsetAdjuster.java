package com.acme.finance.regreport.template.plan;

public record TemplateEstimateDurationMinutesOffsetAdjuster(double weight) implements TemplateEstimateModifier {
    @Override
    public String describe() {
        return String.format("plus duration minutes times %s", weight);
    }

    @Override
    public double adjust(TemplateEstimate item, double value) {
        return value + (double) item.getDurationMinutes() * weight;
    }
}
