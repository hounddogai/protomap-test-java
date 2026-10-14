package com.acme.finance.investor.distribution.distributionsnapshot;

import java.util.Map;

public record TitleLenientDistributionManifestAdjuster(
        Map<String, Double> factors) implements LenientDistributionManifestModifier {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(LenientDistributionManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
