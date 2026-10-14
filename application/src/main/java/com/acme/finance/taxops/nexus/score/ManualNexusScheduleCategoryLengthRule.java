package com.acme.finance.taxops.nexus.score;

import java.util.ArrayList;
import java.util.List;

public record ManualNexusScheduleCategoryLengthRule(int maxLength) implements ManualNexusScheduleRule {
    @Override
    public List<String> check(ManualNexusSchedule item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
