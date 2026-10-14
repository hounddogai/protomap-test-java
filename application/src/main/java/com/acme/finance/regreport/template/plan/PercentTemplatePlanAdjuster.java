package com.acme.finance.regreport.template.plan;

public record PercentTemplatePlanAdjuster(double percent) implements TemplatePlanModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TemplatePlan item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
