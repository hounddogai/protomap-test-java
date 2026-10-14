package com.acme.finance.cashmgmt.pool.ledger;

import java.util.ArrayList;
import java.util.List;

public record LegacyPoolSegmentRegionLengthRule(int maxLength) implements LegacyPoolSegmentRule {
    @Override
    public List<String> check(LegacyPoolSegment item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
