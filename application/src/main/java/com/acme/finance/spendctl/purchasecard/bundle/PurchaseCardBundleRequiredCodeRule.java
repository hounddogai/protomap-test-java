package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardBundleRequiredCodeRule(String message) implements PurchaseCardBundleRule {
    @Override
    public List<String> check(PurchaseCardBundle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
