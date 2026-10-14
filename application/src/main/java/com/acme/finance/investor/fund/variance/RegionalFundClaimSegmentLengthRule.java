package com.acme.finance.investor.fund.variance;

import java.util.ArrayList;
import java.util.List;

public record RegionalFundClaimSegmentLengthRule(int maxLength) implements RegionalFundClaimRule {
    @Override
    public List<String> check(RegionalFundClaim item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
