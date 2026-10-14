package com.acme.finance.revrec.deferral.schedule;

import java.util.List;

public record TieredDeferralScheduleAdjuster(List<Double> bounds, List<Double> rates) implements DeferralScheduleStep {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(DeferralSchedule item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
