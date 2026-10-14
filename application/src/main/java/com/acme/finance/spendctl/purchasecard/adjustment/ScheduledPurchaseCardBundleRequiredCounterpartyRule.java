package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPurchaseCardBundleRequiredCounterpartyRule(
        String message) implements ScheduledPurchaseCardBundleRule {
    @Override
    public List<String> check(ScheduledPurchaseCardBundle item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
