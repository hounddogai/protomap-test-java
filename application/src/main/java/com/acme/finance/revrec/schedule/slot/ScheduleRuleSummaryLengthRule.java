package com.acme.finance.revrec.schedule.slot;

import java.util.ArrayList;
import java.util.List;

public record ScheduleRuleSummaryLengthRule(int maxLength) implements ScheduleRuleRule {
    @Override
    public List<String> check(ScheduleRule item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
