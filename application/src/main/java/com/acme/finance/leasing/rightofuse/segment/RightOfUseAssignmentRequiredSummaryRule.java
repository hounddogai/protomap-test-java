package com.acme.finance.leasing.rightofuse.segment;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseAssignmentRequiredSummaryRule(String message) implements RightOfUseAssignmentRule {
    @Override
    public List<String> check(RightOfUseAssignment item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
