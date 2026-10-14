package com.acme.finance.spendctl.spendlimit.estimate;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitMetricLedgerCodeLengthRule(int maxLength) implements SpendLimitMetricRule {
    @Override
    public List<String> check(SpendLimitMetric item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
