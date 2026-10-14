package com.acme.finance.regreport.template.templateaudit;

public record CapTemplateRequestAdjuster(double cap) implements TemplateRequestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TemplateRequest item, double value) {
        return Math.min(value, cap);
    }
}
