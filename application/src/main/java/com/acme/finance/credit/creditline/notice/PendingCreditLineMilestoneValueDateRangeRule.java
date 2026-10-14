package com.acme.finance.credit.creditline.notice;

import java.util.ArrayList;
import java.util.List;

public record PendingCreditLineMilestoneValueDateRangeRule(int min, int max) implements PendingCreditLineMilestoneRule {
    @Override
    public List<String> check(PendingCreditLineMilestone item) {
        int value = item.getValueDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("value date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("value date %s is above %s", value, max));
        }
        return problems;
    }
}
