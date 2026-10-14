package com.acme.finance.regreport.template.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTemplateTargetAdjuster(double step) implements TemplateTargetModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TemplateTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
