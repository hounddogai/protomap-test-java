package com.acme.finance.regreport.template.summary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTemplateOverrideAdjuster(double step) implements TemplateOverrideStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TemplateOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
