package com.acme.finance.closeops.journal.baseline;

import java.util.ArrayList;
import java.util.List;

public record GlobalJournalAllocationCodeLengthRule(int maxLength) implements GlobalJournalAllocationRule {
    @Override
    public List<String> check(GlobalJournalAllocation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
