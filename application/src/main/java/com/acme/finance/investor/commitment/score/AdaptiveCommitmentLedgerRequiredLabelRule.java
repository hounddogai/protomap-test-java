package com.acme.finance.investor.commitment.score;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCommitmentLedgerRequiredLabelRule(String message) implements AdaptiveCommitmentLedgerRule {
    @Override
    public List<String> check(AdaptiveCommitmentLedger item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
