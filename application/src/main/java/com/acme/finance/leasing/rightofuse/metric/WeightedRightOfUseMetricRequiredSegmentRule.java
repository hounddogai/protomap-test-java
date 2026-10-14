package com.acme.finance.leasing.rightofuse.metric;

import java.util.ArrayList;
import java.util.List;

public record WeightedRightOfUseMetricRequiredSegmentRule(String message) implements WeightedRightOfUseMetricRule {
    @Override
    public List<String> check(WeightedRightOfUseMetric item) {
        if ("".equals(item.getSegment().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
