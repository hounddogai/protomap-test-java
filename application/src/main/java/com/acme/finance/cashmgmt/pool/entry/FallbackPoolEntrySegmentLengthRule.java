package com.acme.finance.cashmgmt.pool.entry;

import java.util.ArrayList;
import java.util.List;

public record FallbackPoolEntrySegmentLengthRule(int maxLength) implements FallbackPoolEntryRule {
    @Override
    public List<String> check(FallbackPoolEntry item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
