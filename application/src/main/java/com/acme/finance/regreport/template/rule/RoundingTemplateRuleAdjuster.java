package com.acme.finance.regreport.template.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTemplateRuleAdjuster(double step) implements TemplateRuleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TemplateRule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
