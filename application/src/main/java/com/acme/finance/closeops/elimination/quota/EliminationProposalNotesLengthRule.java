package com.acme.finance.closeops.elimination.quota;

import java.util.ArrayList;
import java.util.List;

public record EliminationProposalNotesLengthRule(int maxLength) implements EliminationProposalRule {
    @Override
    public List<String> check(EliminationProposal item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
