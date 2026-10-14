package com.acme.finance.regreport.template.rule;

public record PercentTemplateRuleAdjuster(double percent) implements TemplateRuleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TemplateRule item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
