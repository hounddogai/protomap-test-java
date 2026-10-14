package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record GlobalDeferralSummaryRetriesRangeRule(int min, int max) implements GlobalDeferralSummaryRule {
    @Override
    public List<String> check(GlobalDeferralSummary item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
