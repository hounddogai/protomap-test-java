package com.acme.finance.revrec.billing.digest;

import java.util.ArrayList;
import java.util.List;

public record BillingDigestWindowDaysRangeRule(int min, int max) implements BillingDigestRule {
    @Override
    public List<String> check(BillingDigest item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
