package com.acme.finance.investor.capitalcall.ledger;

import java.util.ArrayList;
import java.util.List;

public record LenientCapitalCallLedgerCodeLengthRule(int maxLength) implements LenientCapitalCallLedgerRule {
    @Override
    public List<String> check(LenientCapitalCallLedger item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
