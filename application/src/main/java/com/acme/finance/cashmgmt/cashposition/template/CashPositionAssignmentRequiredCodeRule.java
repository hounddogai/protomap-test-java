package com.acme.finance.cashmgmt.cashposition.template;

import java.util.ArrayList;
import java.util.List;

public record CashPositionAssignmentRequiredCodeRule(String message) implements CashPositionAssignmentRule {
    @Override
    public List<String> check(CashPositionAssignment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
