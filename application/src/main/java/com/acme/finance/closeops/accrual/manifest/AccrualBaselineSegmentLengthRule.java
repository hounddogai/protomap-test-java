package com.acme.finance.closeops.accrual.manifest;

import java.util.ArrayList;
import java.util.List;

public record AccrualBaselineSegmentLengthRule(int maxLength) implements AccrualBaselineRule {
    @Override
    public List<String> check(AccrualBaseline item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
