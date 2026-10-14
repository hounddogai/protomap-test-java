package com.acme.finance.investor.capitalcall.manifest;

import java.util.ArrayList;
import java.util.List;

public record RegionalCapitalCallLedgerRequiredTitleRule(String message) implements RegionalCapitalCallLedgerRule {
    @Override
    public List<String> check(RegionalCapitalCallLedger item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
