package com.acme.finance.revrec.schedule.rollup;

import java.util.ArrayList;
import java.util.List;

public record ScheduleRollupCountryLengthRule(int maxLength) implements ScheduleRollupRule {
    @Override
    public List<String> check(ScheduleRollup item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
