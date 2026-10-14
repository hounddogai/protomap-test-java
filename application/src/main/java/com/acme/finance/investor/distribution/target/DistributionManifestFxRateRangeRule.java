package com.acme.finance.investor.distribution.target;

import java.util.ArrayList;
import java.util.List;

public record DistributionManifestFxRateRangeRule(double min, double max) implements DistributionManifestRule {
    @Override
    public List<String> check(DistributionManifest item) {
        double value = item.getFxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("fx rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
