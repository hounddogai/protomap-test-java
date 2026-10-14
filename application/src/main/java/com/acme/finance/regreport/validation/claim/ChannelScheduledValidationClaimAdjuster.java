package com.acme.finance.regreport.validation.claim;

import java.util.Map;

public record ChannelScheduledValidationClaimAdjuster(
        Map<String, Double> factors) implements ScheduledValidationClaimAdjuster {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(ScheduledValidationClaim item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
