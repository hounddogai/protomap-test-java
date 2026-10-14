package com.acme.finance.investor.commitment.threshold;

import java.util.ArrayList;
import java.util.List;

public record CommitmentLedgerRequiredTitleRule(String message) implements CommitmentLedgerRule {
    @Override
    public List<String> check(CommitmentLedger item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
