package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.ArrayList;
import java.util.List;

public record CashPositionLedgerCodeLengthRule(int maxLength) implements CashPositionLedgerRule {
    @Override
    public List<String> check(CashPositionLedger item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
