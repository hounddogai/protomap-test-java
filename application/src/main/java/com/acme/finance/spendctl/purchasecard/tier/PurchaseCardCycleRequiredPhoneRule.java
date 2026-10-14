package com.acme.finance.spendctl.purchasecard.tier;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardCycleRequiredPhoneRule(String message) implements PurchaseCardCycleRule {
    @Override
    public List<String> check(PurchaseCardCycle item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
