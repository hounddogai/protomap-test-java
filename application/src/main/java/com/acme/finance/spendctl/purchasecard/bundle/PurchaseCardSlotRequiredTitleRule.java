package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardSlotRequiredTitleRule(String message) implements PurchaseCardSlotRule {
    @Override
    public List<String> check(PurchaseCardSlot item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
