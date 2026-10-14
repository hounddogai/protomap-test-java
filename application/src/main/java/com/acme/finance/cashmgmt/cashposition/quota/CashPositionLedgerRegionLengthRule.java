package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.ArrayList;
import java.util.List;

public record CashPositionLedgerRegionLengthRule(int maxLength) implements CashPositionLedgerRule {
    @Override
    public List<String> check(CashPositionLedger item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
