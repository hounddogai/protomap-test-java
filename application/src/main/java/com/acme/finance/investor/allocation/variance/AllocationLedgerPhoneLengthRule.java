package com.acme.finance.investor.allocation.variance;

import java.util.ArrayList;
import java.util.List;

public record AllocationLedgerPhoneLengthRule(int maxLength) implements AllocationLedgerRule {
    @Override
    public List<String> check(AllocationLedger item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
