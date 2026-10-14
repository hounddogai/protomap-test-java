package com.acme.finance.investor.nav.navdigest;

import java.util.Map;

public record RegionStrictNavDigestAdjuster(Map<String, Double> factors) implements StrictNavDigestFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(StrictNavDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
