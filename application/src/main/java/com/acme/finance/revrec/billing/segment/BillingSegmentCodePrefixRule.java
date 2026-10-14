package com.acme.finance.revrec.billing.segment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BillingSegmentCodePrefixRule(String prefix) implements BillingSegmentRule {
    @Override
    public List<String> check(BillingSegment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
