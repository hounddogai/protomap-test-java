package com.acme.finance.regreport.template.templateaudit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTemplateRequestAdjuster(double step) implements TemplateRequestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TemplateRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
