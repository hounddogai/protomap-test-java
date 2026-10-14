package com.acme.finance.investor.commitment.draft;

import java.util.ArrayList;
import java.util.List;

public record CommitmentDraftSequenceRangeRule(int min, int max) implements CommitmentDraftRule {
    @Override
    public List<String> check(CommitmentDraft item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
