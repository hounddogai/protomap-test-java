package com.acme.finance.investor.capitalcall.manifest;

import java.util.ArrayList;
import java.util.List;

public record RegionalCapitalCallLedgerCodeLengthRule(int maxLength) implements RegionalCapitalCallLedgerRule {
    @Override
    public List<String> check(RegionalCapitalCallLedger item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
