package com.acme.finance.investor.nav.batch;

import java.util.ArrayList;
import java.util.List;

public record NavLedgerRequiredCodeRule(String message) implements NavLedgerRule {
    @Override
    public List<String> check(NavLedger item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
