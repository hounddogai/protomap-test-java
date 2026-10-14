package com.acme.finance.fpna.variance.metric;

import java.util.ArrayList;
import java.util.List;

public record VarianceAllocationRequiredSegmentRule(String message) implements VarianceAllocationRule {
    @Override
    public List<String> check(VarianceAllocation item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
