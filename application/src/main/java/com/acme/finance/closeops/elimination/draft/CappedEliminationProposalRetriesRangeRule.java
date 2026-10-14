package com.acme.finance.closeops.elimination.draft;

import java.util.ArrayList;
import java.util.List;

public record CappedEliminationProposalRetriesRangeRule(int min, int max) implements CappedEliminationProposalRule {
    @Override
    public List<String> check(CappedEliminationProposal item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
