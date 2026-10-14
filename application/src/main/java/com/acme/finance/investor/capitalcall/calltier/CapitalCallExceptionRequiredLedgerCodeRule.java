package com.acme.finance.investor.capitalcall.calltier;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallExceptionRequiredLedgerCodeRule(String message) implements CapitalCallExceptionRule {
    @Override
    public List<String> check(CapitalCallException item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
