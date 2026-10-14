package com.acme.finance.spendctl.purchasecard.adjustment;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPurchaseCardBundleCodeLengthRule(int maxLength) implements ScheduledPurchaseCardBundleRule {
    @Override
    public List<String> check(ScheduledPurchaseCardBundle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
