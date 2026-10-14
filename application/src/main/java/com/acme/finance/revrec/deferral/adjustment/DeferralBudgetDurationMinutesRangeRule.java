package com.acme.finance.revrec.deferral.adjustment;

import java.util.ArrayList;
import java.util.List;

public record DeferralBudgetDurationMinutesRangeRule(int min, int max) implements DeferralBudgetRule {
    @Override
    public List<String> check(DeferralBudget item) {
        int value = item.getDurationMinutes();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("duration minutes %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("duration minutes %s is above %s", value, max));
        }
        return problems;
    }
}
