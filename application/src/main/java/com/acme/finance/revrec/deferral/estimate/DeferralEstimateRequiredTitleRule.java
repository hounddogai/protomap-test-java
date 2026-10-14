package com.acme.finance.revrec.deferral.estimate;

import java.util.ArrayList;
import java.util.List;

public record DeferralEstimateRequiredTitleRule(String message) implements DeferralEstimateRule {
    @Override
    public List<String> check(DeferralEstimate item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
