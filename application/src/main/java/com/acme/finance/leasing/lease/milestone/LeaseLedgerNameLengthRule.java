package com.acme.finance.leasing.lease.milestone;

import java.util.ArrayList;
import java.util.List;

public record LeaseLedgerNameLengthRule(int maxLength) implements LeaseLedgerRule {
    @Override
    public List<String> check(LeaseLedger item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
