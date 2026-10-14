package com.acme.finance.regreport.template.plan;

public record CapTemplateDigestAdjuster(double cap) implements TemplateDigestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TemplateDigest item, double value) {
        return Math.min(value, cap);
    }
}
