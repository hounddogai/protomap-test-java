package com.acme.finance.investor.commitment.snapshot;

import java.util.ArrayList;
import java.util.List;

public record PendingCommitmentSnapshotRequiredCodeRule(String message) implements PendingCommitmentSnapshotRule {
    @Override
    public List<String> check(PendingCommitmentSnapshot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
