package com.acme.finance.closeops.consolidation.segment;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationSegmentRequiredCodeRule(String message) implements ConsolidationSegmentRule {
    @Override
    public List<String> check(ConsolidationSegment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
