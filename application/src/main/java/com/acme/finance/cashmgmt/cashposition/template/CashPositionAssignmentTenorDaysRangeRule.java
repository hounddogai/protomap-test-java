package com.acme.finance.cashmgmt.cashposition.template;

import java.util.ArrayList;
import java.util.List;

public record CashPositionAssignmentTenorDaysRangeRule(int min, int max) implements CashPositionAssignmentRule {
    @Override
    public List<String> check(CashPositionAssignment item) {
        int value = item.getTenorDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tenor days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
