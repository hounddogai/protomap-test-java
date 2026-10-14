package com.acme.finance.regreport.template.plan;

public record PercentTemplateEstimateAdjuster(double percent) implements TemplateEstimateModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TemplateEstimate item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
