package com.acme.finance.fpna.planversion.tier;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionMilestoneCodeLengthRule(int maxLength) implements PlanVersionMilestoneRule {
    @Override
    public List<String> check(PlanVersionMilestone item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
