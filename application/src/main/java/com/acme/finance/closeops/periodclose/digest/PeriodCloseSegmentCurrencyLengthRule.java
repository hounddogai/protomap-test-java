package com.acme.finance.closeops.periodclose.digest;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseSegmentCurrencyLengthRule(int maxLength) implements PeriodCloseSegmentRule {
    @Override
    public List<String> check(PeriodCloseSegment item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
