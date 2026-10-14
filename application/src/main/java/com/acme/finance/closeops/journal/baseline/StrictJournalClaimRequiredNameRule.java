package com.acme.finance.closeops.journal.baseline;

import java.util.ArrayList;
import java.util.List;

public record StrictJournalClaimRequiredNameRule(String message) implements StrictJournalClaimRule {
    @Override
    public List<String> check(StrictJournalClaim item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
