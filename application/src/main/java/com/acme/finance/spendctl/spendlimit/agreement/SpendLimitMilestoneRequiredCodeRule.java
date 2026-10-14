package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitMilestoneRequiredCodeRule(String message) implements SpendLimitMilestoneRule {
    @Override
    public List<String> check(SpendLimitMilestone item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
