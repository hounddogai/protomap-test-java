package com.acme.finance.credit.covenant.template;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveCovenantBaselineLedgerCodeLengthRule(int maxLength) implements AdaptiveCovenantBaselineRule {
    @Override
    public List<String> check(AdaptiveCovenantBaseline item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
