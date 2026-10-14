package com.acme.finance.fpna.headcountplan.milestone;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanMilestoneTitleLengthRule(int maxLength) implements HeadcountPlanMilestoneRule {
    @Override
    public List<String> check(HeadcountPlanMilestone item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
