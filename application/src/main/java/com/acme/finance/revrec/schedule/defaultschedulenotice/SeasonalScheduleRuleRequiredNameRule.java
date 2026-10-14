package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.ArrayList;
import java.util.List;

public record SeasonalScheduleRuleRequiredNameRule(String message) implements SeasonalScheduleRuleRule {
    @Override
    public List<String> check(SeasonalScheduleRule item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
