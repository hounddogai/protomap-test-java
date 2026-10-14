package com.acme.finance.closeops.journal.policy;

import java.util.ArrayList;
import java.util.List;

public record JournalLedgerRegionLengthRule(int maxLength) implements JournalLedgerRule {
    @Override
    public List<String> check(JournalLedger item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
