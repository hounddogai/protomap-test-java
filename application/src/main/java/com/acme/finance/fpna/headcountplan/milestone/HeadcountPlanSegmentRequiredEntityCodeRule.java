package com.acme.finance.fpna.headcountplan.milestone;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanSegmentRequiredEntityCodeRule(String message) implements HeadcountPlanSegmentRule {
    @Override
    public List<String> check(HeadcountPlanSegment item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
