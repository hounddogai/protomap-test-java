package com.acme.finance.spendctl.spendlimit.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record SpendLimitAssignmentRequiredNotesRule(String message) implements SpendLimitAssignmentRule {
    @Override
    public List<String> check(SpendLimitAssignment item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
