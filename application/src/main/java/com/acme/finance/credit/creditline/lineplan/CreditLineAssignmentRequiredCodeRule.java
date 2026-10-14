package com.acme.finance.credit.creditline.lineplan;

import java.util.ArrayList;
import java.util.List;

public record CreditLineAssignmentRequiredCodeRule(String message) implements CreditLineAssignmentRule {
    @Override
    public List<String> check(CreditLineAssignment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
