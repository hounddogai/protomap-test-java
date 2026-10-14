package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.List;

public record ManualScheduleRuleNameLengthRule(int maxLength) implements ManualScheduleRuleRule {
    @Override
    public List<String> check(ManualScheduleRule item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
