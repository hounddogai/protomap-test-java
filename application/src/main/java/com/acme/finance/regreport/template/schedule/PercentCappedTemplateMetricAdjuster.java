package com.acme.finance.regreport.template.schedule;

public record PercentCappedTemplateMetricAdjuster(double percent) implements CappedTemplateMetricFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedTemplateMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
