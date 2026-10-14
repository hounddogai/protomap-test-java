package com.acme.finance.spendctl.purchasecard.policy;

import java.util.ArrayList;
import java.util.List;

public record ManualPurchaseCardSlotRequiredCodeRule(String message) implements ManualPurchaseCardSlotRule {
    @Override
    public List<String> check(ManualPurchaseCardSlot item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
