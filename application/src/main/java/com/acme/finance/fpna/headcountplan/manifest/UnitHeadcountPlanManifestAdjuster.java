package com.acme.finance.fpna.headcountplan.manifest;

import java.util.Map;

public record UnitHeadcountPlanManifestAdjuster(Map<String, Double> factors) implements HeadcountPlanManifestModifier {
    @Override
    public String describe() {
        return "by unit";
    }

    @Override
    public double adjust(HeadcountPlanManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
