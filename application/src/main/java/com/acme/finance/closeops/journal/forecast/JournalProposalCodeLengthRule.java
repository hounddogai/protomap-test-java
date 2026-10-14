package com.acme.finance.closeops.journal.forecast;

import java.util.ArrayList;
import java.util.List;

public record JournalProposalCodeLengthRule(int maxLength) implements JournalProposalRule {
    @Override
    public List<String> check(JournalProposal item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
