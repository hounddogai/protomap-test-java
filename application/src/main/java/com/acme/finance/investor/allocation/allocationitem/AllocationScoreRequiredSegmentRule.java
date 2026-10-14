package com.acme.finance.investor.allocation.allocationitem;

import java.util.ArrayList;
import java.util.List;

public record AllocationScoreRequiredSegmentRule(String message) implements AllocationScoreRule {
    @Override
    public List<String> check(AllocationScore item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
