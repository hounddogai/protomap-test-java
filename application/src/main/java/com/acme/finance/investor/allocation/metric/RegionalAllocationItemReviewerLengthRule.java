package com.acme.finance.investor.allocation.metric;

import java.util.ArrayList;
import java.util.List;

public record RegionalAllocationItemReviewerLengthRule(int maxLength) implements RegionalAllocationItemRule {
    @Override
    public List<String> check(RegionalAllocationItem item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
