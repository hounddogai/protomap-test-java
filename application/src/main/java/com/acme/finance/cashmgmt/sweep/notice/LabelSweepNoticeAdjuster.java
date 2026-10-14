package com.acme.finance.cashmgmt.sweep.notice;

import java.util.Map;

public record LabelSweepNoticeAdjuster(Map<String, Double> factors) implements SweepNoticeFactor {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(SweepNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
