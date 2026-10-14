package com.acme.finance.investor.nav.batch;

import java.util.ArrayList;
import java.util.List;

public record NavLedgerCodeLengthRule(int maxLength) implements NavLedgerRule {
    @Override
    public List<String> check(NavLedger item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
