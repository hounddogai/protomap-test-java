package com.acme.finance.credit.creditline.assignment;

import java.util.ArrayList;
import java.util.List;

public record TieredCreditLineAssignmentRequiredCodeRule(String message) implements TieredCreditLineAssignmentRule {
    @Override
    public List<String> check(TieredCreditLineAssignment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
