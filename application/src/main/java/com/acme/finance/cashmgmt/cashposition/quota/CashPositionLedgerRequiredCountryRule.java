package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.ArrayList;
import java.util.List;

public record CashPositionLedgerRequiredCountryRule(String message) implements CashPositionLedgerRule {
    @Override
    public List<String> check(CashPositionLedger item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
