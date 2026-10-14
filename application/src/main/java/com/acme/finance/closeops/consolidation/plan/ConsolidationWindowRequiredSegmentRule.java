package com.acme.finance.closeops.consolidation.plan;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationWindowRequiredSegmentRule(String message) implements ConsolidationWindowRule {
    @Override
    public List<String> check(ConsolidationWindow item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
