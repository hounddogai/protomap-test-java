package com.acme.finance.revrec.billing.snapshot;

import java.util.ArrayList;
import java.util.List;

public record CappedBillingSnapshotRevisionRangeRule(int min, int max) implements CappedBillingSnapshotRule {
    @Override
    public List<String> check(CappedBillingSnapshot item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
