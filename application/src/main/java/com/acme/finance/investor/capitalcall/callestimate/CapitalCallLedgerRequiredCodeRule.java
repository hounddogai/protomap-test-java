package com.acme.finance.investor.capitalcall.callestimate;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallLedgerRequiredCodeRule(String message) implements CapitalCallLedgerRule {
    @Override
    public List<String> check(CapitalCallLedger item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
