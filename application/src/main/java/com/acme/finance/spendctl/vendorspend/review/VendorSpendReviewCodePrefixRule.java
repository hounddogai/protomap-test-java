package com.acme.finance.spendctl.vendorspend.review;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record VendorSpendReviewCodePrefixRule(String prefix) implements VendorSpendReviewRule {
    @Override
    public List<String> check(VendorSpendReview item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
