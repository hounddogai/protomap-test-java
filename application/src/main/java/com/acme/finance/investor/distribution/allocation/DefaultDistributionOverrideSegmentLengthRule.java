package com.acme.finance.investor.distribution.allocation;

import java.util.ArrayList;
import java.util.List;

public record DefaultDistributionOverrideSegmentLengthRule(int maxLength) implements DefaultDistributionOverrideRule {
    @Override
    public List<String> check(DefaultDistributionOverride item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
