package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.List;

public record ManualScheduleRuleTenorDaysRangeRule(int min, int max) implements ManualScheduleRuleRule {
    @Override
    public List<String> check(ManualScheduleRule item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
