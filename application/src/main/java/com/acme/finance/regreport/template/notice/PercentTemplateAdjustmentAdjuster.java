package com.acme.finance.regreport.template.notice;

public record PercentTemplateAdjustmentAdjuster(double percent) implements TemplateAdjustmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TemplateAdjustment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
