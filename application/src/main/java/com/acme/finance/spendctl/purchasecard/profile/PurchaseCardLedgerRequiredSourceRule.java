package com.acme.finance.spendctl.purchasecard.profile;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardLedgerRequiredSourceRule(String message) implements PurchaseCardLedgerRule {
    @Override
    public List<String> check(PurchaseCardLedger item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
