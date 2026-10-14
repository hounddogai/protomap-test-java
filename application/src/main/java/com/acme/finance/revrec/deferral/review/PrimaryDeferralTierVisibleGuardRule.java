package com.acme.finance.revrec.deferral.review;

import java.util.ArrayList;
import java.util.List;

public record PrimaryDeferralTierVisibleGuardRule(int limit) implements PrimaryDeferralTierRule {
    @Override
    public List<String> check(PrimaryDeferralTier item) {
        if (item.isVisible() && item.getCreatedAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("created at %s exceeds %s while visible", item.getCreatedAt(), limit)));
        }
        return new ArrayList<>();
    }
}
