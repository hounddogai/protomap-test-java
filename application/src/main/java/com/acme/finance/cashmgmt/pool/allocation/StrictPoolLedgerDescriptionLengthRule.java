package com.acme.finance.cashmgmt.pool.allocation;

import java.util.ArrayList;
import java.util.List;

public record StrictPoolLedgerDescriptionLengthRule(int maxLength) implements StrictPoolLedgerRule {
    @Override
    public List<String> check(StrictPoolLedger item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
