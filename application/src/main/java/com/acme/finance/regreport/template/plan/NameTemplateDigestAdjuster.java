package com.acme.finance.regreport.template.plan;

import java.util.Map;

public record NameTemplateDigestAdjuster(Map<String, Double> factors) implements TemplateDigestFactor {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(TemplateDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
