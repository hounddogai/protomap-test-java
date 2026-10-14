package com.acme.finance.regreport.template.templatenotice;

public record CapDefaultTemplateAdjustmentAdjuster(double cap) implements DefaultTemplateAdjustmentAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(DefaultTemplateAdjustment item, double value) {
        return Math.min(value, cap);
    }
}
