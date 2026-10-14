package com.acme.finance.investor.commitment.score;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCommitmentLedgerLabelLengthRule(int maxLength) implements AdaptiveCommitmentLedgerRule {
    @Override
    public List<String> check(AdaptiveCommitmentLedger item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
