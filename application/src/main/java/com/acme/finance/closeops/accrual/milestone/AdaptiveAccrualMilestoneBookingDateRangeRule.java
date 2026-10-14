package com.acme.finance.closeops.accrual.milestone;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveAccrualMilestoneBookingDateRangeRule(int min, int max) implements AdaptiveAccrualMilestoneRule {
    @Override
    public List<String> check(AdaptiveAccrualMilestone item) {
        int value = item.getBookingDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("booking date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("booking date %s is above %s", value, max));
        }
        return problems;
    }
}
