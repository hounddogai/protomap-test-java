package com.acme.finance.closeops.consolidation.digest;

import java.util.List;

public record TieredConsolidationDigestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements ConsolidationDigestFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ConsolidationDigest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
