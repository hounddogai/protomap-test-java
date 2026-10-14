package com.acme.finance.investor.commitment.snapshot;

import java.util.ArrayList;
import java.util.List;

public record GlobalCommitmentSnapshotGlAccountLengthRule(int maxLength) implements GlobalCommitmentSnapshotRule {
    @Override
    public List<String> check(GlobalCommitmentSnapshot item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
