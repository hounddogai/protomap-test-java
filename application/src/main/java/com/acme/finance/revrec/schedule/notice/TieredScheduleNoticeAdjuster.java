package com.acme.finance.revrec.schedule.notice;

import java.util.List;

public record TieredScheduleNoticeAdjuster(List<Double> bounds, List<Double> rates) implements ScheduleNoticeModifier {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(ScheduleNotice item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
