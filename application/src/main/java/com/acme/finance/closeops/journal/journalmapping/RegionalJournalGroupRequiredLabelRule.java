package com.acme.finance.closeops.journal.journalmapping;

import java.util.ArrayList;
import java.util.List;

public record RegionalJournalGroupRequiredLabelRule(String message) implements RegionalJournalGroupRule {
    @Override
    public List<String> check(RegionalJournalGroup item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
