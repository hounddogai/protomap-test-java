package com.acme.finance.regreport.template.audit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTemplateMappingAdjuster(double step) implements TemplateMappingModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TemplateMapping item, double value) {
        return Numbers.roundTo(value, step);
    }
}
