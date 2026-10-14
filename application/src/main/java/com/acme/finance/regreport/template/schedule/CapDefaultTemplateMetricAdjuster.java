package com.acme.finance.regreport.template.schedule;

public record CapDefaultTemplateMetricAdjuster(double cap) implements DefaultTemplateMetricStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultTemplateMetric item, double value) {
        return Math.min(value, cap);
    }
}
