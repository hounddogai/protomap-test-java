package com.acme.finance.spendctl.receipt.cycle;

import java.util.ArrayList;
import java.util.List;

public record ReceiptBudgetRequiredPhoneRule(String message) implements ReceiptBudgetRule {
    @Override
    public List<String> check(ReceiptBudget item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
