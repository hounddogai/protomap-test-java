package com.acme.finance.regreport.template.templatenotice;

public record PercentDefaultTemplateAdjustmentAdjuster(double percent) implements DefaultTemplateAdjustmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultTemplateAdjustment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
