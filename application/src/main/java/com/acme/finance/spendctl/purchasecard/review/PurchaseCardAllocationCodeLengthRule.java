package com.acme.finance.spendctl.purchasecard.review;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardAllocationCodeLengthRule(int maxLength) implements PurchaseCardAllocationRule {
    @Override
    public List<String> check(PurchaseCardAllocation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
