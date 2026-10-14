package com.acme.finance.regreport.template.templatemanifest;

public record MinimumTemplatePolicyAdjuster(double minimum) implements TemplatePolicyAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TemplatePolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
