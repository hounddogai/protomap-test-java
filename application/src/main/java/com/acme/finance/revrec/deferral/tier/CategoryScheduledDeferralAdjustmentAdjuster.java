package com.acme.finance.revrec.deferral.tier;

import java.util.Map;

public record CategoryScheduledDeferralAdjustmentAdjuster(
        Map<String, Double> factors) implements ScheduledDeferralAdjustmentFactor {
    @Override
    public String describe() {
        return "by category";
    }

    @Override
    public double adjust(ScheduledDeferralAdjustment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
