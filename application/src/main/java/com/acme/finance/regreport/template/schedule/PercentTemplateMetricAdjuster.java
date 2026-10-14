package com.acme.finance.regreport.template.schedule;

public record PercentTemplateMetricAdjuster(double percent) implements TemplateMetricStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TemplateMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
