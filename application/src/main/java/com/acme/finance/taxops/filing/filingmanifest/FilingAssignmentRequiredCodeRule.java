package com.acme.finance.taxops.filing.filingmanifest;

import java.util.ArrayList;
import java.util.List;

public record FilingAssignmentRequiredCodeRule(String message) implements FilingAssignmentRule {
    @Override
    public List<String> check(FilingAssignment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
