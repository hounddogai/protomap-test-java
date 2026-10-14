package com.acme.finance.regreport.filing.template;

public record MinimumFilingTemplateAdjuster(double minimum) implements FilingTemplateFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FilingTemplate item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
