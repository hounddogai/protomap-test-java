package com.acme.finance.credit.creditline.lineassignment;

import java.util.ArrayList;
import java.util.List;

public record LenientCreditLineAssignmentRequiredCodeRule(String message) implements LenientCreditLineAssignmentRule {
    @Override
    public List<String> check(LenientCreditLineAssignment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
