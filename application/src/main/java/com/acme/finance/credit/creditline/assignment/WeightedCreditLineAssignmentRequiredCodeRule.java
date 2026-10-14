package com.acme.finance.credit.creditline.assignment;

import java.util.ArrayList;
import java.util.List;

public record WeightedCreditLineAssignmentRequiredCodeRule(String message) implements WeightedCreditLineAssignmentRule {
    @Override
    public List<String> check(WeightedCreditLineAssignment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
