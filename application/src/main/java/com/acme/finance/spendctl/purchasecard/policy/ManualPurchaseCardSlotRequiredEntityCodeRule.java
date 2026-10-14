package com.acme.finance.spendctl.purchasecard.policy;

import java.util.ArrayList;
import java.util.List;

public record ManualPurchaseCardSlotRequiredEntityCodeRule(String message) implements ManualPurchaseCardSlotRule {
    @Override
    public List<String> check(ManualPurchaseCardSlot item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
