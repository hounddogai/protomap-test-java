package com.acme.finance.cashmgmt.pool.ledger;

import java.util.ArrayList;
import java.util.List;

public record LegacyPoolSegmentRequiredNameRule(String message) implements LegacyPoolSegmentRule {
    @Override
    public List<String> check(LegacyPoolSegment item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
