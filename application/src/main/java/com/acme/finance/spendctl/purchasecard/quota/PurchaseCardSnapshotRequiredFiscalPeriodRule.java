package com.acme.finance.spendctl.purchasecard.quota;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardSnapshotRequiredFiscalPeriodRule(String message) implements PurchaseCardSnapshotRule {
    @Override
    public List<String> check(PurchaseCardSnapshot item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
