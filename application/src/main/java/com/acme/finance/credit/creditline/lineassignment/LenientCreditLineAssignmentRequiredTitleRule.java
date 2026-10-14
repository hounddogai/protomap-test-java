package com.acme.finance.credit.creditline.lineassignment;

import java.util.ArrayList;
import java.util.List;

public record LenientCreditLineAssignmentRequiredTitleRule(String message) implements LenientCreditLineAssignmentRule {
    @Override
    public List<String> check(LenientCreditLineAssignment item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
