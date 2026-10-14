package com.acme.finance.regreport.template.schedule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedTemplateMetricAdjuster(double step) implements CappedTemplateMetricFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedTemplateMetric item, double value) {
        return Numbers.roundTo(value, step);
    }
}
