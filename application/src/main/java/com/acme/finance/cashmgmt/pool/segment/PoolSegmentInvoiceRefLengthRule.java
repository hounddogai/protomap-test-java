package com.acme.finance.cashmgmt.pool.segment;

import java.util.ArrayList;
import java.util.List;

public record PoolSegmentInvoiceRefLengthRule(int maxLength) implements PoolSegmentRule {
    @Override
    public List<String> check(PoolSegment item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
