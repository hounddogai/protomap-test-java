package com.acme.finance.revrec.schedule.schedulenotice;

import java.util.Map;

public record SourceStrictScheduleNoticeAdjuster(Map<String, Double> factors) implements StrictScheduleNoticeFactor {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(StrictScheduleNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
