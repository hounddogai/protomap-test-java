package com.acme.finance.investor.commitment.score;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCommitmentLedgerRequiredNotesRule(String message) implements AdaptiveCommitmentLedgerRule {
    @Override
    public List<String> check(AdaptiveCommitmentLedger item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
