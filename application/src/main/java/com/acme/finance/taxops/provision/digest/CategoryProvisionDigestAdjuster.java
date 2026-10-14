package com.acme.finance.taxops.provision.digest;

import java.util.Map;

public record CategoryProvisionDigestAdjuster(Map<String, Double> factors) implements ProvisionDigestAdjuster {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(ProvisionDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
