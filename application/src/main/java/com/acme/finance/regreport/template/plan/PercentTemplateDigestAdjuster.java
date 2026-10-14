package com.acme.finance.regreport.template.plan;

public record PercentTemplateDigestAdjuster(double percent) implements TemplateDigestFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TemplateDigest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
