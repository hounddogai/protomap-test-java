package com.acme.finance.leasing.amortization.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record AmortizationOverrideSegmentLengthRule(int maxLength) implements AmortizationOverrideRule {
    @Override
    public List<String> check(AmortizationOverride item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
