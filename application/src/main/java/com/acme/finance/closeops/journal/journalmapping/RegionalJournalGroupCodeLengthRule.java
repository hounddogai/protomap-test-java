package com.acme.finance.closeops.journal.journalmapping;

import java.util.ArrayList;
import java.util.List;

public record RegionalJournalGroupCodeLengthRule(int maxLength) implements RegionalJournalGroupRule {
    @Override
    public List<String> check(RegionalJournalGroup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
