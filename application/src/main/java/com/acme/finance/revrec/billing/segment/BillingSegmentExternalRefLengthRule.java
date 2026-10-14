package com.acme.finance.revrec.billing.segment;

import java.util.ArrayList;
import java.util.List;

public record BillingSegmentExternalRefLengthRule(int maxLength) implements BillingSegmentRule {
    @Override
    public List<String> check(BillingSegment item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
