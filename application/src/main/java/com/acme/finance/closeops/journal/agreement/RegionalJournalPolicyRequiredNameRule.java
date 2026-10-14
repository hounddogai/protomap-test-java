package com.acme.finance.closeops.journal.agreement;

import java.util.ArrayList;
import java.util.List;

public record RegionalJournalPolicyRequiredNameRule(String message) implements RegionalJournalPolicyRule {
    @Override
    public List<String> check(RegionalJournalPolicy item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
