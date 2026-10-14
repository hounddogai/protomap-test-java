package com.acme.finance.revrec.deferral.audit;

import java.util.ArrayList;
import java.util.List;

public record TieredDeferralSnapshotStartsAtRangeRule(int min, int max) implements TieredDeferralSnapshotRule {
    @Override
    public List<String> check(TieredDeferralSnapshot item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
