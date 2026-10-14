package com.acme.finance.cashmgmt.cashposition.template;

import java.util.ArrayList;
import java.util.List;

public record CashPositionAssignmentRequiredLabelRule(String message) implements CashPositionAssignmentRule {
    @Override
    public List<String> check(CashPositionAssignment item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
