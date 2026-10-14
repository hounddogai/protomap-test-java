package com.acme.finance.revrec.schedule.defaultschedulenotice;

import java.util.ArrayList;
import java.util.List;

public record SeasonalScheduleRuleCodeLengthRule(int maxLength) implements SeasonalScheduleRuleRule {
    @Override
    public List<String> check(SeasonalScheduleRule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
