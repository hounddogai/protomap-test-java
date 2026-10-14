package com.acme.finance.spendctl.receipt.receiptscore;

import java.util.ArrayList;
import java.util.List;

public record FallbackReceiptBudgetLabelLengthRule(int maxLength) implements FallbackReceiptBudgetRule {
    @Override
    public List<String> check(FallbackReceiptBudget item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
