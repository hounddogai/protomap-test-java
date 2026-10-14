package com.acme.finance.investor.commitment.assignment;

import java.util.ArrayList;
import java.util.List;

public record CommitmentSnapshotApprovedGuardRule(int limit) implements CommitmentSnapshotRule {
    @Override
    public List<String> check(CommitmentSnapshot item) {
        if (item.isApproved() && item.getExpiresAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("expires at %s exceeds %s while approved", item.getExpiresAt(), limit)));
        }
        return new ArrayList<>();
    }
}
