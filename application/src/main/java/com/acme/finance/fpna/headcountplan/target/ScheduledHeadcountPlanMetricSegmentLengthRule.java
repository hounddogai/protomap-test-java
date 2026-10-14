package com.acme.finance.fpna.headcountplan.target;

import java.util.ArrayList;
import java.util.List;

public record ScheduledHeadcountPlanMetricSegmentLengthRule(int maxLength) implements ScheduledHeadcountPlanMetricRule {
    @Override
    public List<String> check(ScheduledHeadcountPlanMetric item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
