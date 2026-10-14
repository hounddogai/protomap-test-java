package com.acme.finance.spendctl.receipt.request;

import java.util.ArrayList;
import java.util.List;

public record RegionalReceiptRuleRequiredTitleRule(String message) implements RegionalReceiptRuleRule {
    @Override
    public List<String> check(RegionalReceiptRule item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
