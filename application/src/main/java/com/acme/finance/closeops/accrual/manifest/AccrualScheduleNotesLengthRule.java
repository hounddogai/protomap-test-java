package com.acme.finance.closeops.accrual.manifest;

import java.util.ArrayList;
import java.util.List;

public record AccrualScheduleNotesLengthRule(int maxLength) implements AccrualScheduleRule {
    @Override
    public List<String> check(AccrualSchedule item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
