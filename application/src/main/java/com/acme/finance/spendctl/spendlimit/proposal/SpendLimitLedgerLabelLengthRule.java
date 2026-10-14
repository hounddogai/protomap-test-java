package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitLedgerLabelLengthRule(int maxLength) implements SpendLimitLedgerRule {
    @Override
    public List<String> check(SpendLimitLedger item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
