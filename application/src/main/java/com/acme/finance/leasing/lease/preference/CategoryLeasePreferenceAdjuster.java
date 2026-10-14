package com.acme.finance.leasing.lease.preference;

import java.util.Map;

public record CategoryLeasePreferenceAdjuster(Map<String, Double> factors) implements LeasePreferenceModifier {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(LeasePreference item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
