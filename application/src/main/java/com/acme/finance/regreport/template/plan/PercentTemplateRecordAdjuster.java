package com.acme.finance.regreport.template.plan;

public record PercentTemplateRecordAdjuster(double percent) implements TemplateRecordModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TemplateRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
