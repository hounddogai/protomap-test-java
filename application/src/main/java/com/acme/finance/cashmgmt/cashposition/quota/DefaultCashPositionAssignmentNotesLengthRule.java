package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.ArrayList;
import java.util.List;

public record DefaultCashPositionAssignmentNotesLengthRule(int maxLength) implements DefaultCashPositionAssignmentRule {
    @Override
    public List<String> check(DefaultCashPositionAssignment item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
