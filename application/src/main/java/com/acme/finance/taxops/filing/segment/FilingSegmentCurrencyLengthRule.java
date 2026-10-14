package com.acme.finance.taxops.filing.segment;

import java.util.ArrayList;
import java.util.List;

public record FilingSegmentCurrencyLengthRule(int maxLength) implements FilingSegmentRule {
    @Override
    public List<String> check(FilingSegment item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
