package com.acme.finance.investor.commitment.commitmentsnapshot;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCommitmentSnapshotApprovedGuardRule(int limit) implements ScheduledCommitmentSnapshotRule {
    @Override
    public List<String> check(ScheduledCommitmentSnapshot item) {
        if (item.isApproved() && item.getPriority() > limit) {
            return new ArrayList<>(List.of(
                    String.format("priority %s exceeds %s while approved", item.getPriority(), limit)));
        }
        return new ArrayList<>();
    }
}
