package com.acme.finance.regreport.template.allocation;

public record CapDefaultTemplateEstimateAdjuster(double cap) implements DefaultTemplateEstimateStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultTemplateEstimate item, double value) {
        return Math.min(value, cap);
    }
}
