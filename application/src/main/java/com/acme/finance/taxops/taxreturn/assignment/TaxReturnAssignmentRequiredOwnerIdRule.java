package com.acme.finance.taxops.taxreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnAssignmentRequiredOwnerIdRule(String message) implements TaxReturnAssignmentRule {
    @Override
    public List<String> check(TaxReturnAssignment item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
