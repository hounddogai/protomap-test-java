package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.ArrayList;
import java.util.List;

public record PrimaryVendorSpendRollupReviewerLengthRule(int maxLength) implements PrimaryVendorSpendRollupRule {
    @Override
    public List<String> check(PrimaryVendorSpendRollup item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
