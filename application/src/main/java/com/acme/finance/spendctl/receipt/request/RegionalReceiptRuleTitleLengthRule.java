package com.acme.finance.spendctl.receipt.request;

import java.util.ArrayList;
import java.util.List;

public record RegionalReceiptRuleTitleLengthRule(int maxLength) implements RegionalReceiptRuleRule {
    @Override
    public List<String> check(RegionalReceiptRule item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
