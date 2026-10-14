package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPurchaseCardBundleUnitLengthRule(int maxLength) implements ScheduledPurchaseCardBundleRule {
    @Override
    public List<String> check(ScheduledPurchaseCardBundle item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
