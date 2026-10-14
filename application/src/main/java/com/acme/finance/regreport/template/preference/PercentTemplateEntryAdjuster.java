package com.acme.finance.regreport.template.preference;

public record PercentTemplateEntryAdjuster(double percent) implements TemplateEntryAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TemplateEntry item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
