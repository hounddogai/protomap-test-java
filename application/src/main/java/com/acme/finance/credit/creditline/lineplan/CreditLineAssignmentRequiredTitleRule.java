package com.acme.finance.credit.creditline.lineplan;

import java.util.ArrayList;
import java.util.List;

public record CreditLineAssignmentRequiredTitleRule(String message) implements CreditLineAssignmentRule {
    @Override
    public List<String> check(CreditLineAssignment item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
