package com.acme.finance.closeops.journal.batch;

import java.util.ArrayList;
import java.util.List;

public record RollingJournalThresholdLedgerCodeLengthRule(int maxLength) implements RollingJournalThresholdRule {
    @Override
    public List<String> check(RollingJournalThreshold item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
