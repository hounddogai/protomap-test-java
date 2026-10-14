package com.acme.finance.fpna.allocation.plan;

import java.util.ArrayList;
import java.util.List;

public record AllocationPlanTitleLengthRule(int maxLength) implements AllocationPlanRule {
    @Override
    public List<String> check(AllocationPlan item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
