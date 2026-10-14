package com.acme.finance.spendctl.receipt.notice;

import java.util.ArrayList;
import java.util.List;

public record PrimaryReceiptRuleCodeLengthRule(int maxLength) implements PrimaryReceiptRuleRule {
    @Override
    public List<String> check(PrimaryReceiptRule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
