package com.acme.finance.leasing.rightofuse.manifest;

import java.util.Map;

public record LocaleRightOfUseManifestAdjuster(Map<String, Double> factors) implements RightOfUseManifestStep {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(RightOfUseManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
