package com.acme.finance.spendctl.purchasecard.cardtier;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardDigestRequiredExternalRefRule(String message) implements PurchaseCardDigestRule {
    @Override
    public List<String> check(PurchaseCardDigest item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
