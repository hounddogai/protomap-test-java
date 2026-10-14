package com.acme.finance.spendctl.purchasecard.profile;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardLedgerSourceLengthRule(int maxLength) implements PurchaseCardLedgerRule {
    @Override
    public List<String> check(PurchaseCardLedger item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
