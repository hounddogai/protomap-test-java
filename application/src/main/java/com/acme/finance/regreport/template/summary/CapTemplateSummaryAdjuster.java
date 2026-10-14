package com.acme.finance.regreport.template.summary;

public record CapTemplateSummaryAdjuster(double cap) implements TemplateSummaryStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TemplateSummary item, double value) {
        return Math.min(value, cap);
    }
}
