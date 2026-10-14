package com.acme.finance.spendctl.spendlimit.agreement;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitMilestonePrincipalRangeRule(double min, double max) implements SpendLimitMilestoneRule {
    @Override
    public List<String> check(SpendLimitMilestone item) {
        double value = item.getPrincipal();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("principal %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
