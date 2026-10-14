package com.acme.finance.credit.creditline.profile;

import java.util.ArrayList;
import java.util.List;

public record DefaultCreditLineAssignmentWindowDaysRangeRule(
        int min,
        int max) implements DefaultCreditLineAssignmentRule {
    @Override
    public List<String> check(DefaultCreditLineAssignment item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
