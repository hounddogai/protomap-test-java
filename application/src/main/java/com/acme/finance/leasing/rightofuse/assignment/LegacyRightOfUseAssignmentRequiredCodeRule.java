package com.acme.finance.leasing.rightofuse.assignment;

import java.util.ArrayList;
import java.util.List;

public record LegacyRightOfUseAssignmentRequiredCodeRule(String message) implements LegacyRightOfUseAssignmentRule {
    @Override
    public List<String> check(LegacyRightOfUseAssignment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
