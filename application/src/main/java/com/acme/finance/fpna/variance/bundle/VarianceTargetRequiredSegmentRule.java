package com.acme.finance.fpna.variance.bundle;

import java.util.ArrayList;
import java.util.List;

public record VarianceTargetRequiredSegmentRule(String message) implements VarianceTargetRule {
    @Override
    public List<String> check(VarianceTarget item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
