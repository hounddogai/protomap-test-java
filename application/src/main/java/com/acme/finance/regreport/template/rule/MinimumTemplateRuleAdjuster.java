package com.acme.finance.regreport.template.rule;

public record MinimumTemplateRuleAdjuster(double minimum) implements TemplateRuleModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TemplateRule item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
