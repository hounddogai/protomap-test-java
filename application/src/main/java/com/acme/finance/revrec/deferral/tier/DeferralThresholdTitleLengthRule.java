package com.acme.finance.revrec.deferral.tier;

import java.util.ArrayList;
import java.util.List;

public record DeferralThresholdTitleLengthRule(int maxLength) implements DeferralThresholdRule {
    @Override
    public List<String> check(DeferralThreshold item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
