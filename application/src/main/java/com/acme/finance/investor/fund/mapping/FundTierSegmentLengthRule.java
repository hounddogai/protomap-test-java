package com.acme.finance.investor.fund.mapping;

import java.util.ArrayList;
import java.util.List;

public record FundTierSegmentLengthRule(int maxLength) implements FundTierRule {
    @Override
    public List<String> check(FundTier item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
