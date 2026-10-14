package com.acme.finance.regreport.template.schedule;

public record MinimumDefaultTemplateMetricAdjuster(double minimum) implements DefaultTemplateMetricStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(DefaultTemplateMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
