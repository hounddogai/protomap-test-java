package com.acme.finance.closeops.journal.policy;

import java.util.ArrayList;
import java.util.List;

public record JournalLedgerLabelLengthRule(int maxLength) implements JournalLedgerRule {
    @Override
    public List<String> check(JournalLedger item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
