package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.ArrayList;
import java.util.List;

public record DefaultCashPositionAssignmentLabelLengthRule(int maxLength) implements DefaultCashPositionAssignmentRule {
    @Override
    public List<String> check(DefaultCashPositionAssignment item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
