package com.acme.finance.fpna.allocation.notice;

import java.util.ArrayList;
import java.util.List;

public record AllocationLedgerTitleLengthRule(int maxLength) implements AllocationLedgerRule {
    @Override
    public List<String> check(AllocationLedger item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
