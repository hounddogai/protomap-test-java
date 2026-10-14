package com.acme.finance.regreport.template.exception;

public record CapRegionalTemplateDigestAdjuster(double cap) implements RegionalTemplateDigestFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalTemplateDigest item, double value) {
        return Math.min(value, cap);
    }
}
