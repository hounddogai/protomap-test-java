package com.acme.finance.regreport.template.exception;

public record CapTemplateExceptionAdjuster(double cap) implements TemplateExceptionModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TemplateException item, double value) {
        return Math.min(value, cap);
    }
}
