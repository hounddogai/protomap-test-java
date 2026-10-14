package com.acme.finance.credit.creditline.target;

import java.util.ArrayList;
import java.util.List;

public record CreditLineMetricLedgerCodeLengthRule(int maxLength) implements CreditLineMetricRule {
    @Override
    public List<String> check(CreditLineMetric item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
