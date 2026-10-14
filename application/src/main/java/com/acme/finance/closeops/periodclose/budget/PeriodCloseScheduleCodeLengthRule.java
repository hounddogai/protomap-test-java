package com.acme.finance.closeops.periodclose.budget;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseScheduleCodeLengthRule(int maxLength) implements PeriodCloseScheduleRule {
    @Override
    public List<String> check(PeriodCloseSchedule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
