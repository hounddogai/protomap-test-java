package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTemplateRollupAdjuster(double step) implements TemplateRollupModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TemplateRollup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
