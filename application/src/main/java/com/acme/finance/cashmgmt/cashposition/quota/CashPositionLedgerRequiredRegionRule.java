package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.ArrayList;
import java.util.List;

public record CashPositionLedgerRequiredRegionRule(String message) implements CashPositionLedgerRule {
    @Override
    public List<String> check(CashPositionLedger item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
