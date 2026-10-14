package com.acme.finance.spendctl.purchasecard.cardquota;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardTargetRequiredOwnerIdRule(String message) implements PurchaseCardTargetRule {
    @Override
    public List<String> check(PurchaseCardTarget item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
