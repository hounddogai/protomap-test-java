package com.acme.finance.taxops.withholding.schedule;

import java.util.ArrayList;
import java.util.List;

public record RollingWithholdingScheduleTitleLengthRule(int maxLength) implements RollingWithholdingScheduleRule {
    @Override
    public List<String> check(RollingWithholdingSchedule item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
