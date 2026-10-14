package com.acme.finance.investor.distribution.budget;

import java.util.ArrayList;
import java.util.List;

public record DistributionSegmentCodeLengthRule(int maxLength) implements DistributionSegmentRule {
    @Override
    public List<String> check(DistributionSegment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
