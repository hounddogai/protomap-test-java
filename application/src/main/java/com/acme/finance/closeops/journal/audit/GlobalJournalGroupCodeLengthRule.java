package com.acme.finance.closeops.journal.audit;

import java.util.ArrayList;
import java.util.List;

public record GlobalJournalGroupCodeLengthRule(int maxLength) implements GlobalJournalGroupRule {
    @Override
    public List<String> check(GlobalJournalGroup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
