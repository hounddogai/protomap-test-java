package com.acme.finance.taxops.withholding.estimate;

import java.util.Map;

public record NameScheduledWithholdingNoticeAdjuster(
        Map<String, Double> factors) implements ScheduledWithholdingNoticeStep {
    @Override
    public String describe() {
        return "by name";
    }

    @Override
    public double adjust(ScheduledWithholdingNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
