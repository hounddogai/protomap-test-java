package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardBundleRequiredTitleRule(String message) implements PurchaseCardBundleRule {
    @Override
    public List<String> check(PurchaseCardBundle item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
