package com.acme.finance.investor.commitment.threshold;

import java.util.ArrayList;
import java.util.List;

public record CommitmentLedgerRevisionRangeRule(int min, int max) implements CommitmentLedgerRule {
    @Override
    public List<String> check(CommitmentLedger item) {
        int value = item.getRevision();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("revision %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
