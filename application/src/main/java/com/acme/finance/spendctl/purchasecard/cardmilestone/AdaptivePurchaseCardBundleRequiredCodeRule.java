package com.acme.finance.spendctl.purchasecard.cardmilestone;

import java.util.ArrayList;
import java.util.List;

public record AdaptivePurchaseCardBundleRequiredCodeRule(String message) implements AdaptivePurchaseCardBundleRule {
    @Override
    public List<String> check(AdaptivePurchaseCardBundle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
