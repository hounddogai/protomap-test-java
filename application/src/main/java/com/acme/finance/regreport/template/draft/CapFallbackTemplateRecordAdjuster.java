package com.acme.finance.regreport.template.draft;

public record CapFallbackTemplateRecordAdjuster(double cap) implements FallbackTemplateRecordModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackTemplateRecord item, double value) {
        return Math.min(value, cap);
    }
}
