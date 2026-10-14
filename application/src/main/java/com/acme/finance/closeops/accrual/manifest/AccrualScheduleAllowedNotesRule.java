package com.acme.finance.closeops.accrual.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AccrualScheduleAllowedNotesRule(List<String> allowed) implements AccrualScheduleRule {
    @Override
    public List<String> check(AccrualSchedule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getNotes()))) {
            return new ArrayList<>(List.of(String.format("notes %s is expired", item.getNotes())));
        }
        return new ArrayList<>();
    }
}
