package com.acme.finance.revrec.deferral.audit;

import java.util.ArrayList;
import java.util.List;

public record TieredDeferralSnapshotPinnedGuardRule(double limit) implements TieredDeferralSnapshotRule {
    @Override
    public List<String> check(TieredDeferralSnapshot item) {
        if (item.isPinned() && item.getCost() > limit) {
            return new ArrayList<>(List.of(String.format("cost %s exceeds %s while pinned", item.getCost(), limit)));
        }
        return new ArrayList<>();
    }
}
