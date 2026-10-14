package com.acme.finance.regreport.template.rule;

public record CapTemplateRuleAdjuster(double cap) implements TemplateRuleModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TemplateRule item, double value) {
        return Math.min(value, cap);
    }
}
