package com.acme.finance.spendctl.purchasecard.quota;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardSnapshotRequiredCounterpartyRule(String message) implements PurchaseCardSnapshotRule {
    @Override
    public List<String> check(PurchaseCardSnapshot item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
