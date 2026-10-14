package com.acme.finance.investor.capitalcall.calltier;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallExceptionLedgerCodeLengthRule(int maxLength) implements CapitalCallExceptionRule {
    @Override
    public List<String> check(CapitalCallException item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
