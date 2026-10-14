package com.acme.finance.investor.commitment.forecast;

import java.util.ArrayList;
import java.util.List;

public record CommitmentAdjustmentNotesLengthRule(int maxLength) implements CommitmentAdjustmentRule {
    @Override
    public List<String> check(CommitmentAdjustment item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
