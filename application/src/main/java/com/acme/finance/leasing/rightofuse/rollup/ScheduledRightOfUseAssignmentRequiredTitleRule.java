package com.acme.finance.leasing.rightofuse.rollup;

import java.util.ArrayList;
import java.util.List;

public record ScheduledRightOfUseAssignmentRequiredTitleRule(
        String message) implements ScheduledRightOfUseAssignmentRule {
    @Override
    public List<String> check(ScheduledRightOfUseAssignment item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
