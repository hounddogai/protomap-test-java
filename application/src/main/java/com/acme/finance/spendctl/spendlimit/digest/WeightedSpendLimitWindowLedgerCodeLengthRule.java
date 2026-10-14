package com.acme.finance.spendctl.spendlimit.digest;

import java.util.ArrayList;
import java.util.List;

public record WeightedSpendLimitWindowLedgerCodeLengthRule(int maxLength) implements WeightedSpendLimitWindowRule {
    @Override
    public List<String> check(WeightedSpendLimitWindow item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
