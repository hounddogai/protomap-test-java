package com.acme.finance.closeops.journal.score;

import java.util.ArrayList;
import java.util.List;

public record JournalAllocationCodeLengthRule(int maxLength) implements JournalAllocationRule {
    @Override
    public List<String> check(JournalAllocation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
