package com.acme.finance.regreport.template.allocation;

public record PercentDefaultTemplateEstimateAdjuster(double percent) implements DefaultTemplateEstimateStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultTemplateEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
