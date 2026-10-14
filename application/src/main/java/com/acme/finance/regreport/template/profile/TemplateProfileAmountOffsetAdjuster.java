package com.acme.finance.regreport.template.profile;

public record TemplateProfileAmountOffsetAdjuster(double weight) implements TemplateProfileStep {
    @Override
    public String describe() {
        return String.format("plus amount times %s", weight);
    }

    @Override
    public double adjust(TemplateProfile item, double value) {
        return value + item.getAmount() * weight;
    }
}
