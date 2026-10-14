package com.acme.finance.spendctl.vendorspend.digest;

import java.util.Map;

public record ChannelVendorSpendDigestAdjuster(Map<String, Double> factors) implements VendorSpendDigestAdjuster {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(VendorSpendDigest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
