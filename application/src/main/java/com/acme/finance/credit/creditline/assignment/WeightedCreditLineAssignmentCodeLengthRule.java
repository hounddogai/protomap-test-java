package com.acme.finance.credit.creditline.assignment;

import java.util.ArrayList;
import java.util.List;

public record WeightedCreditLineAssignmentCodeLengthRule(int maxLength) implements WeightedCreditLineAssignmentRule {
    @Override
    public List<String> check(WeightedCreditLineAssignment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
