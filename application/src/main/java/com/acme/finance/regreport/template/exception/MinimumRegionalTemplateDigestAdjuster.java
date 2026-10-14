package com.acme.finance.regreport.template.exception;

public record MinimumRegionalTemplateDigestAdjuster(double minimum) implements RegionalTemplateDigestFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalTemplateDigest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
