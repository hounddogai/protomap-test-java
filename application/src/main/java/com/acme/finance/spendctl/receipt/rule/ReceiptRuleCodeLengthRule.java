package com.acme.finance.spendctl.receipt.rule;

import java.util.ArrayList;
import java.util.List;

public record ReceiptRuleCodeLengthRule(int maxLength) implements ReceiptRuleRule {
    @Override
    public List<String> check(ReceiptRule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
