package com.acme.finance.revrec.schedule.rule;

import java.util.ArrayList;
import java.util.List;

public record PendingScheduleOverrideSourceLengthRule(int maxLength) implements PendingScheduleOverrideRule {
    @Override
    public List<String> check(PendingScheduleOverride item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
