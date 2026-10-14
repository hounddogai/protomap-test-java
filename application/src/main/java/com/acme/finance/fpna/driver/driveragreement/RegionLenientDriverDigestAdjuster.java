package com.acme.finance.fpna.driver.driveragreement;

import java.util.Map;

public record RegionLenientDriverDigestAdjuster(Map<String, Double> factors) implements LenientDriverDigestFactor {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(LenientDriverDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
