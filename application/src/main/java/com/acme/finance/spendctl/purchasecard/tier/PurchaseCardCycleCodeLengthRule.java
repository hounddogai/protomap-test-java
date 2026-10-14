package com.acme.finance.spendctl.purchasecard.tier;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardCycleCodeLengthRule(int maxLength) implements PurchaseCardCycleRule {
    @Override
    public List<String> check(PurchaseCardCycle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
