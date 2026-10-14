package com.acme.finance.regreport.template.manifest;

import java.util.Map;

public record ChannelFallbackTemplateManifestAdjuster(
        Map<String, Double> factors) implements FallbackTemplateManifestModifier {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(FallbackTemplateManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
