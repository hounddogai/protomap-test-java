package com.acme.finance.closeops.journal.journalpreference;

import java.util.ArrayList;
import java.util.List;

public record ManualJournalAdjustmentCodeLengthRule(int maxLength) implements ManualJournalAdjustmentRule {
    @Override
    public List<String> check(ManualJournalAdjustment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
