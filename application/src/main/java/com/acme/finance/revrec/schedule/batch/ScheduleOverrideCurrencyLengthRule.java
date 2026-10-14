package com.acme.finance.revrec.schedule.batch;

import java.util.ArrayList;
import java.util.List;

public record ScheduleOverrideCurrencyLengthRule(int maxLength) implements ScheduleOverrideRule {
    @Override
    public List<String> check(ScheduleOverride item) {
        int size = item.getCurrency().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("currency is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
