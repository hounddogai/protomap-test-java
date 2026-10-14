package com.acme.finance.investor.commitment.snapshot;

import java.util.ArrayList;
import java.util.List;

public record PendingCommitmentSnapshotFiscalPeriodLengthRule(int maxLength) implements PendingCommitmentSnapshotRule {
    @Override
    public List<String> check(PendingCommitmentSnapshot item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
