package com.acme.finance.leasing.lease.rollup;

import java.util.Map;

public record ChannelLeaseDigestAdjuster(Map<String, Double> factors) implements LeaseDigestAdjuster {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(LeaseDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
