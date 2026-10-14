package com.acme.finance.spendctl.purchasecard.snapshot;

import java.util.ArrayList;
import java.util.List;

public record FallbackPurchaseCardSnapshotSequenceRangeRule(
        int min,
        int max) implements FallbackPurchaseCardSnapshotRule {
    @Override
    public List<String> check(FallbackPurchaseCardSnapshot item) {
        int value = item.getSequence();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("sequence %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("sequence %s is above %s", value, max));
        }
        return problems;
    }
}
