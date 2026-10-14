package com.acme.finance.fpna.scenario.allocation;

import java.util.ArrayList;
import java.util.List;

public record PrimaryScenarioAuditReviewerLengthRule(int maxLength) implements PrimaryScenarioAuditRule {
    @Override
    public List<String> check(PrimaryScenarioAudit item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
