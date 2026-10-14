package com.acme.finance.closeops.periodclose.budget;

import java.util.ArrayList;
import java.util.List;

public record PeriodCloseScheduleDescriptionLengthRule(int maxLength) implements PeriodCloseScheduleRule {
    @Override
    public List<String> check(PeriodCloseSchedule item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
