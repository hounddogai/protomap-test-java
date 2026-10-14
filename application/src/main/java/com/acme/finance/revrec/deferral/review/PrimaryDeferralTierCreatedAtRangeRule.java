package com.acme.finance.revrec.deferral.review;

import java.util.ArrayList;
import java.util.List;

public record PrimaryDeferralTierCreatedAtRangeRule(int min, int max) implements PrimaryDeferralTierRule {
    @Override
    public List<String> check(PrimaryDeferralTier item) {
        int value = item.getCreatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("created at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
