package com.acme.finance.investor.capitalcall.ledger;

import java.util.ArrayList;
import java.util.List;

public record LenientCapitalCallLedgerRequiredNameRule(String message) implements LenientCapitalCallLedgerRule {
    @Override
    public List<String> check(LenientCapitalCallLedger item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
