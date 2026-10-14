package com.acme.finance.fpna.planversion.threshold;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionNoticeSegmentLengthRule(int maxLength) implements PlanVersionNoticeRule {
    @Override
    public List<String> check(PlanVersionNotice item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
