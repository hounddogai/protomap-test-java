package com.acme.finance.spendctl.receipt.cycle;

import java.util.ArrayList;
import java.util.List;

public record ReceiptBudgetLabelLengthRule(int maxLength) implements ReceiptBudgetRule {
    @Override
    public List<String> check(ReceiptBudget item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
