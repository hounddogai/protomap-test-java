package com.acme.finance.revrec.deferral.tier;

import java.util.ArrayList;
import java.util.List;

public record CappedDeferralTierPinnedGuardRule(double limit) implements CappedDeferralTierRule {
    @Override
    public List<String> check(CappedDeferralTier item) {
        if (item.isPinned() && item.getCost() > limit) {
            return new ArrayList<>(List.of(String.format("cost %s exceeds %s while pinned", item.getCost(), limit)));
        }
        return new ArrayList<>();
    }
}
