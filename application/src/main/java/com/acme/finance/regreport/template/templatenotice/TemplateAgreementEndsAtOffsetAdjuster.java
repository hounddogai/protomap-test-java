package com.acme.finance.regreport.template.templatenotice;

public record TemplateAgreementEndsAtOffsetAdjuster(double weight) implements TemplateAgreementModifier {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(TemplateAgreement item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
