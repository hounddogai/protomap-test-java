package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.ArrayList;
import java.util.List;

public record CappedPurchaseCardMetricTitleLengthRule(int maxLength) implements CappedPurchaseCardMetricRule {
    @Override
    public List<String> check(CappedPurchaseCardMetric item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
