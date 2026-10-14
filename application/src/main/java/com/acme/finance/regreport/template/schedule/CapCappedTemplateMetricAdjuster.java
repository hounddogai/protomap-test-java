package com.acme.finance.regreport.template.schedule;

public record CapCappedTemplateMetricAdjuster(double cap) implements CappedTemplateMetricFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedTemplateMetric item, double value) {
        return Math.min(value, cap);
    }
}
