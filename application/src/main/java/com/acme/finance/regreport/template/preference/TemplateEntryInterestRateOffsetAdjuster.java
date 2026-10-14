package com.acme.finance.regreport.template.preference;

public record TemplateEntryInterestRateOffsetAdjuster(double weight) implements TemplateEntryAdjuster {
    @Override
    public String describe() {
        return String.format("plus interest rate times %s", weight);
    }

    @Override
    public double adjust(TemplateEntry item, double value) {
        return value + item.getInterestRate() * weight;
    }
}
