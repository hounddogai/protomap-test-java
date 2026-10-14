package com.acme.finance.regreport.filing.score;

import java.util.ArrayList;
import java.util.List;

public record FilingAssignmentRequiredOwnerIdRule(String message) implements FilingAssignmentRule {
    @Override
    public List<String> check(FilingAssignment item) {
        if ("".equals(item.getOwnerId().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
