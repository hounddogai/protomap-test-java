package com.acme.finance.regreport.template.manifest;

public record PercentFallbackTemplateManifestAdjuster(double percent) implements FallbackTemplateManifestModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackTemplateManifest item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
