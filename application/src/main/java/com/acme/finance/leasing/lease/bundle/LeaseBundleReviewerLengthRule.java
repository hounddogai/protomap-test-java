package com.acme.finance.leasing.lease.bundle;

import java.util.ArrayList;
import java.util.List;

public record LeaseBundleReviewerLengthRule(int maxLength) implements LeaseBundleRule {
    @Override
    public List<String> check(LeaseBundle item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
