package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitSnapshotRevisionRangeRule(int min, int max) implements SpendLimitSnapshotRule {
    @Override
    public List<String> check(SpendLimitSnapshot item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
