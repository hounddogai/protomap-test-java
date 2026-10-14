package com.acme.finance.regreport.template.templatenotice;

import java.util.Map;

public record LabelTemplateAgreementAdjuster(Map<String, Double> factors) implements TemplateAgreementModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(TemplateAgreement item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
