package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record FallbackDeferralOverrideDurationMinutesRangeRule(
        int min,
        int max) implements FallbackDeferralOverrideRule {
    @Override
    public List<String> check(FallbackDeferralOverride item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
