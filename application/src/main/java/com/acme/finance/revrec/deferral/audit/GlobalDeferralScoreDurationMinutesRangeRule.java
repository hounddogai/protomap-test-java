package com.acme.finance.revrec.deferral.audit;

import java.util.ArrayList;
import java.util.List;

public record GlobalDeferralScoreDurationMinutesRangeRule(int min, int max) implements GlobalDeferralScoreRule {
    @Override
    public List<String> check(GlobalDeferralScore item) {
        int value = item.getDurationMinutes();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("duration minutes %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
