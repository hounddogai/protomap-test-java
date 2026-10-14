package com.acme.finance.cashmgmt.pool.score;

import java.util.ArrayList;
import java.util.List;

public record RegionalPoolLedgerCategoryLengthRule(int maxLength) implements RegionalPoolLedgerRule {
    @Override
    public List<String> check(RegionalPoolLedger item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
