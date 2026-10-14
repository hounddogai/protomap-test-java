package com.acme.finance.investor.capitalcall.calltier;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallScheduleUnitLengthRule(int maxLength) implements CapitalCallScheduleRule {
    @Override
    public List<String> check(CapitalCallSchedule item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
