package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.List;

public record ManualScheduleRuleRequiredNameRule(String message) implements ManualScheduleRuleRule {
    @Override
    public List<String> check(ManualScheduleRule item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
