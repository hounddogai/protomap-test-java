package com.acme.finance.cashmgmt.pool.segment;

import java.util.ArrayList;
import java.util.List;

public record PoolSegmentRequiredCodeRule(String message) implements PoolSegmentRule {
    @Override
    public List<String> check(PoolSegment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
