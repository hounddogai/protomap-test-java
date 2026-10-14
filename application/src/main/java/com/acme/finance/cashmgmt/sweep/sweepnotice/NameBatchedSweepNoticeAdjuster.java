package com.acme.finance.cashmgmt.sweep.sweepnotice;

import java.util.Map;

public record NameBatchedSweepNoticeAdjuster(Map<String, Double> factors) implements BatchedSweepNoticeAdjuster {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(BatchedSweepNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
