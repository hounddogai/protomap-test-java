package com.acme.finance.cashmgmt.pool.segment;

import java.util.ArrayList;
import java.util.List;

public record PoolSegmentRequiredInvoiceRefRule(String message) implements PoolSegmentRule {
    @Override
    public List<String> check(PoolSegment item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
