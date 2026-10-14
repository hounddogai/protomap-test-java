package com.acme.finance.leasing.renewal.schedule;

import java.util.Map;

public record ChannelRenewalScheduleAdjuster(Map<String, Double> factors) implements RenewalScheduleFactor {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(RenewalSchedule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
