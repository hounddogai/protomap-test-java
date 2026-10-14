package com.acme.finance.revrec.deferral.estimate;

import java.util.ArrayList;
import java.util.List;

public record DeferralEstimateRetriesRangeRule(int min, int max) implements DeferralEstimateRule {
    @Override
    public List<String> check(DeferralEstimate item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
