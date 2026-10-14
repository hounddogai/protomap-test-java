package com.acme.finance.spendctl.purchasecard.policy;

import java.util.ArrayList;
import java.util.List;

public record GlobalPurchaseCardMetricCountryLengthRule(int maxLength) implements GlobalPurchaseCardMetricRule {
    @Override
    public List<String> check(GlobalPurchaseCardMetric item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
