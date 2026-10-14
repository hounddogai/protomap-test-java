package com.acme.finance.leasing.renewal.forecast;

import java.util.Map;

public record ChannelRenewalNoticeAdjuster(Map<String, Double> factors) implements RenewalNoticeAdjuster {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(RenewalNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
