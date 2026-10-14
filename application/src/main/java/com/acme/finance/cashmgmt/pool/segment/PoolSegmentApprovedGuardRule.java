package com.acme.finance.cashmgmt.pool.segment;

import java.util.ArrayList;
import java.util.List;

public record PoolSegmentApprovedGuardRule(int limit) implements PoolSegmentRule {
    @Override
    public List<String> check(PoolSegment item) {
        if (item.isApproved() && item.getValueDate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("value date %s exceeds %s while approved", item.getValueDate(), limit)));
        }
        return new ArrayList<>();
    }
}
