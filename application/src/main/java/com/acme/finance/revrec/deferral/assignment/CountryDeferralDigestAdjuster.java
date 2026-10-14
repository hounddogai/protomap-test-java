package com.acme.finance.revrec.deferral.assignment;

import java.util.Map;

public record CountryDeferralDigestAdjuster(Map<String, Double> factors) implements DeferralDigestAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(DeferralDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
