package com.acme.finance.investor.commitment.commitmentsnapshot;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCommitmentSnapshotRequiredFiscalPeriodRule(
        String message) implements ScheduledCommitmentSnapshotRule {
    @Override
    public List<String> check(ScheduledCommitmentSnapshot item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
