package com.acme.finance.investor.commitment.snapshot;

import java.util.ArrayList;
import java.util.List;

public record PendingCommitmentSnapshotPriorityRangeRule(int min, int max) implements PendingCommitmentSnapshotRule {
    @Override
    public List<String> check(PendingCommitmentSnapshot item) {
        int value = item.getPriority();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("priority %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
