package com.acme.finance.investor.nav.budget;

import java.util.ArrayList;
import java.util.List;

public record NavScheduleNameLengthRule(int maxLength) implements NavScheduleRule {
    @Override
    public List<String> check(NavSchedule item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
