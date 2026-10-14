package com.acme.finance.regreport.template.summary;

public record PercentTemplateSummaryAdjuster(double percent) implements TemplateSummaryStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TemplateSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
