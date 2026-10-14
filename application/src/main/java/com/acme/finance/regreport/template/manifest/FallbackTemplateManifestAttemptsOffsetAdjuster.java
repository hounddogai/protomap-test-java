package com.acme.finance.regreport.template.manifest;

public record FallbackTemplateManifestAttemptsOffsetAdjuster(
        double weight) implements FallbackTemplateManifestModifier {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(FallbackTemplateManifest item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
