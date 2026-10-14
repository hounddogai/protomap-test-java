package com.acme.finance.regreport.template.templateaudit;

public record PercentTemplateRequestAdjuster(double percent) implements TemplateRequestFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TemplateRequest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
