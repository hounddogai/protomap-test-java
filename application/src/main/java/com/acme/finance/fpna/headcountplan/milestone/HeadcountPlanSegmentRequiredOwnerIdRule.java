package com.acme.finance.fpna.headcountplan.milestone;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanSegmentRequiredOwnerIdRule(String message) implements HeadcountPlanSegmentRule {
    @Override
    public List<String> check(HeadcountPlanSegment item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
