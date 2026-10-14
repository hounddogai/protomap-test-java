package com.acme.finance.revrec.billing.metric;

import java.util.ArrayList;
import java.util.List;

public record RegionalBillingSegmentRequiredLocaleRule(String message) implements RegionalBillingSegmentRule {
    @Override
    public List<String> check(RegionalBillingSegment item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
