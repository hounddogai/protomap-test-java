package com.acme.finance.revrec.deferral.assignment;

import java.util.ArrayList;
import java.util.List;

public record FallbackDeferralBundleDurationMinutesRangeRule(int min, int max) implements FallbackDeferralBundleRule {
    @Override
    public List<String> check(FallbackDeferralBundle item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
