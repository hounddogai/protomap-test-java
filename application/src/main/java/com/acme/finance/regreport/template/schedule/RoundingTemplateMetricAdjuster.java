package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTemplateMetricAdjuster(double step) implements TemplateMetricStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TemplateMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
