package com.acme.finance.investor.nav.batch;

import java.util.ArrayList;
import java.util.List;

public record NavLedgerRequiredNameRule(String message) implements NavLedgerRule {
    @Override
    public List<String> check(NavLedger item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
