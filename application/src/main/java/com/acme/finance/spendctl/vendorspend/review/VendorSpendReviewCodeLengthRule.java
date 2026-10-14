package com.acme.finance.spendctl.vendorspend.review;

import java.util.ArrayList;
import java.util.List;

public record VendorSpendReviewCodeLengthRule(int maxLength) implements VendorSpendReviewRule {
    @Override
    public List<String> check(VendorSpendReview item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
