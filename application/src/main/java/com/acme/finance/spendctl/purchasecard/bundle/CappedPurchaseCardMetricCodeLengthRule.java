package com.acme.finance.spendctl.purchasecard.bundle;

import java.util.ArrayList;
import java.util.List;

public record CappedPurchaseCardMetricCodeLengthRule(int maxLength) implements CappedPurchaseCardMetricRule {
    @Override
    public List<String> check(CappedPurchaseCardMetric item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
