package com.acme.finance.closeops.journal.forecast;

import java.util.ArrayList;
import java.util.List;

public record JournalProposalRequiredDescriptionRule(String message) implements JournalProposalRule {
    @Override
    public List<String> check(JournalProposal item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
