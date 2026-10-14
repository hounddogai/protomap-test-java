package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPurchaseCardBundleRequiredNameRule(String message) implements ScheduledPurchaseCardBundleRule {
    @Override
    public List<String> check(ScheduledPurchaseCardBundle item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
