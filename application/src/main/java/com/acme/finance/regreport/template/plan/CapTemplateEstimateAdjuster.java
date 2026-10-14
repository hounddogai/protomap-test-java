package com.acme.finance.regreport.template.plan;

public record CapTemplateEstimateAdjuster(double cap) implements TemplateEstimateModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TemplateEstimate item, double value) {
        return Math.min(value, cap);
    }
}
