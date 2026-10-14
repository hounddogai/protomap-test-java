package com.acme.finance.revrec.schedule.agreement;

import java.util.ArrayList;
import java.util.List;

public record ScheduleAssignmentRequiredLedgerCodeRule(String message) implements ScheduleAssignmentRule {
    @Override
    public List<String> check(ScheduleAssignment item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
