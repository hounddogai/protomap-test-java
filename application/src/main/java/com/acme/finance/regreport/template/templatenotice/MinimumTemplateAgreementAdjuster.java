package com.acme.finance.regreport.template.templatenotice;

public record MinimumTemplateAgreementAdjuster(double minimum) implements TemplateAgreementModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(TemplateAgreement item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
