package com.acme.finance.cashmgmt.cashposition.template;

import java.util.ArrayList;
import java.util.List;

public record CashPositionAssignmentCodeLengthRule(int maxLength) implements CashPositionAssignmentRule {
    @Override
    public List<String> check(CashPositionAssignment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
