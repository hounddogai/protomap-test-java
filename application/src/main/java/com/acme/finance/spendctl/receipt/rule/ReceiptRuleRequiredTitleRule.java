package com.acme.finance.spendctl.receipt.rule;

import java.util.ArrayList;
import java.util.List;

public record ReceiptRuleRequiredTitleRule(String message) implements ReceiptRuleRule {
    @Override
    public List<String> check(ReceiptRule item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
