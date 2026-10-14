package com.acme.finance.investor.commitment.commitmentsnapshot;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCommitmentSnapshotFiscalPeriodLengthRule(
        int maxLength) implements ScheduledCommitmentSnapshotRule {
    @Override
    public List<String> check(ScheduledCommitmentSnapshot item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
