package com.acme.finance.cashmgmt.pool.ledger;

import java.util.ArrayList;
import java.util.List;

public record FallbackPoolLedgerTitleLengthRule(int maxLength) implements FallbackPoolLedgerRule {
    @Override
    public List<String> check(FallbackPoolLedger item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
