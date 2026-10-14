package com.acme.finance.spendctl.purchasecard.schedule;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardMappingLabelLengthRule(int maxLength) implements PurchaseCardMappingRule {
    @Override
    public List<String> check(PurchaseCardMapping item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
