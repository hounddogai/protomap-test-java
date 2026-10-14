package com.acme.finance.revrec.deferral.tier;

import java.util.ArrayList;
import java.util.List;

public record DeferralThresholdRequiredTitleRule(String message) implements DeferralThresholdRule {
    @Override
    public List<String> check(DeferralThreshold item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
