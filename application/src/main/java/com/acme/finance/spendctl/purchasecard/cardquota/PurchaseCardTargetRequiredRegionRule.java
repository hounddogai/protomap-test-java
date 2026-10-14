package com.acme.finance.spendctl.purchasecard.cardquota;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardTargetRequiredRegionRule(String message) implements PurchaseCardTargetRule {
    @Override
    public List<String> check(PurchaseCardTarget item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
