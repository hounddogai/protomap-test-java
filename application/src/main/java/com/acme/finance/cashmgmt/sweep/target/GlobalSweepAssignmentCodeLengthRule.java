package com.acme.finance.cashmgmt.sweep.target;

import java.util.ArrayList;
import java.util.List;

public record GlobalSweepAssignmentCodeLengthRule(int maxLength) implements GlobalSweepAssignmentRule {
    @Override
    public List<String> check(GlobalSweepAssignment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
