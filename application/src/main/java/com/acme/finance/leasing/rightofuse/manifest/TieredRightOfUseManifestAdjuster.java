package com.acme.finance.leasing.rightofuse.manifest;

import java.util.List;

public record TieredRightOfUseManifestAdjuster(
        List<Double> bounds,
        List<Double> rates) implements RightOfUseManifestStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(RightOfUseManifest item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
