package com.acme.finance.closeops.journal.score;

import java.util.ArrayList;
import java.util.List;

public record JournalAllocationCountryLengthRule(int maxLength) implements JournalAllocationRule {
    @Override
    public List<String> check(JournalAllocation item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
