package com.acme.finance.investor.capitalcall.rule;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallRuleLedgerCodeLengthRule(int maxLength) implements CapitalCallRuleRule {
    @Override
    public List<String> check(CapitalCallRule item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
