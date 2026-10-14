package com.acme.finance.revrec.schedule.metric;

import java.util.ArrayList;
import java.util.List;

public record ScheduledScheduleRuleCodeLengthRule(int maxLength) implements ScheduledScheduleRuleRule {
    @Override
    public List<String> check(ScheduledScheduleRule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
