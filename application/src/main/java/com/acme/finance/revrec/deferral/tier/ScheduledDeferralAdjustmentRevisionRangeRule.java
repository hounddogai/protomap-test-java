package com.acme.finance.revrec.deferral.tier;

import java.util.ArrayList;
import java.util.List;

public record ScheduledDeferralAdjustmentRevisionRangeRule(
        int min,
        int max) implements ScheduledDeferralAdjustmentRule {
    @Override
    public List<String> check(ScheduledDeferralAdjustment item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
