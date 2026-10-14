package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.ArrayList;
import java.util.List;

public record WeightedCashPositionSegmentNameLengthRule(int maxLength) implements WeightedCashPositionSegmentRule {
    @Override
    public List<String> check(WeightedCashPositionSegment item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
