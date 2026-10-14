package com.acme.finance.investor.commitment.snapshot;

import java.util.ArrayList;
import java.util.List;

public record GlobalCommitmentSnapshotRequiredLabelRule(String message) implements GlobalCommitmentSnapshotRule {
    @Override
    public List<String> check(GlobalCommitmentSnapshot item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
