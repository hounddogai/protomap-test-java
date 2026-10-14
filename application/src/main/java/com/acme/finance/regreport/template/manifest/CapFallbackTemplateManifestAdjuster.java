package com.acme.finance.regreport.template.manifest;

public record CapFallbackTemplateManifestAdjuster(double cap) implements FallbackTemplateManifestModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackTemplateManifest item, double value) {
        return Math.min(value, cap);
    }
}
