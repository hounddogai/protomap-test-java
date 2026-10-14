package com.acme.finance.credit.creditline.assignment;

import java.util.ArrayList;
import java.util.List;

public record TieredCreditLineAssignmentCodeLengthRule(int maxLength) implements TieredCreditLineAssignmentRule {
    @Override
    public List<String> check(TieredCreditLineAssignment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
