package com.acme.finance.fpna.planversion.baseline;

import java.util.ArrayList;
import java.util.List;

public record ScheduledPlanVersionRequestTitleLengthRule(int maxLength) implements ScheduledPlanVersionRequestRule {
    @Override
    public List<String> check(ScheduledPlanVersionRequest item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
