package com.acme.finance.regreport.template.profile;

public record PercentTemplateProfileAdjuster(double percent) implements TemplateProfileStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TemplateProfile item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
