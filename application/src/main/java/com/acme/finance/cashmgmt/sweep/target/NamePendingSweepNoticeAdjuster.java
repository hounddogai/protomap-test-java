package com.acme.finance.cashmgmt.sweep.target;

import java.util.Map;

public record NamePendingSweepNoticeAdjuster(Map<String, Double> factors) implements PendingSweepNoticeModifier {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(PendingSweepNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
