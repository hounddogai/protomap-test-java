package com.acme.finance.regreport.template.preference;

public record PercentTemplateThresholdAdjuster(double percent) implements TemplateThresholdFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TemplateThreshold item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
