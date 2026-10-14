package com.acme.finance.revrec.billing.billingsegment;

import java.util.ArrayList;
import java.util.List;

public record WeightedBillingSegmentExpiresAtRangeRule(int min, int max) implements WeightedBillingSegmentRule {
    @Override
    public List<String> check(WeightedBillingSegment item) {
        int value = item.getExpiresAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("expires at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
