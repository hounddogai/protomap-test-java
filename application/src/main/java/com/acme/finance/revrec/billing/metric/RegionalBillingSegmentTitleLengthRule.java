package com.acme.finance.revrec.billing.metric;

import java.util.ArrayList;
import java.util.List;

public record RegionalBillingSegmentTitleLengthRule(int maxLength) implements RegionalBillingSegmentRule {
    @Override
    public List<String> check(RegionalBillingSegment item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
