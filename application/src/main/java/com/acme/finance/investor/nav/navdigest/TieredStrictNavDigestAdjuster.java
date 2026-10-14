package com.acme.finance.investor.nav.navdigest;

import java.util.List;

public record TieredStrictNavDigestAdjuster(List<Double> bounds, List<Double> rates) implements StrictNavDigestFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(StrictNavDigest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
