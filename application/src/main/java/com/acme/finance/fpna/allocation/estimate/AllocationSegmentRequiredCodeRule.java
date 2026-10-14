package com.acme.finance.fpna.allocation.estimate;

import java.util.ArrayList;
import java.util.List;

public record AllocationSegmentRequiredCodeRule(String message) implements AllocationSegmentRule {
    @Override
    public List<String> check(AllocationSegment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
