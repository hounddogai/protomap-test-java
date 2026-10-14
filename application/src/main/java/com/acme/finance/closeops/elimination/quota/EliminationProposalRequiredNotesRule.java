package com.acme.finance.closeops.elimination.quota;

import java.util.ArrayList;
import java.util.List;

public record EliminationProposalRequiredNotesRule(String message) implements EliminationProposalRule {
    @Override
    public List<String> check(EliminationProposal item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
