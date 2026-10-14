package com.acme.finance.closeops.journal.policy;

import java.util.ArrayList;
import java.util.List;

public record RegionalJournalLedgerRegionLengthRule(int maxLength) implements RegionalJournalLedgerRule {
    @Override
    public List<String> check(RegionalJournalLedger item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
