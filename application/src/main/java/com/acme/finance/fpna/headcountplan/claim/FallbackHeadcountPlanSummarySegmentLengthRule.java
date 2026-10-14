package com.acme.finance.fpna.headcountplan.claim;

import java.util.ArrayList;
import java.util.List;

public record FallbackHeadcountPlanSummarySegmentLengthRule(int maxLength) implements FallbackHeadcountPlanSummaryRule {
    @Override
    public List<String> check(FallbackHeadcountPlanSummary item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
