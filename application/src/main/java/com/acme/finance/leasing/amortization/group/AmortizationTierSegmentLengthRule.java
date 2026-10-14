package com.acme.finance.leasing.amortization.group;

import java.util.ArrayList;
import java.util.List;

public record AmortizationTierSegmentLengthRule(int maxLength) implements AmortizationTierRule {
    @Override
    public List<String> check(AmortizationTier item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
