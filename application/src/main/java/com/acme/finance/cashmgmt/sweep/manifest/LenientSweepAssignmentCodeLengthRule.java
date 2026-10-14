package com.acme.finance.cashmgmt.sweep.manifest;

import java.util.ArrayList;
import java.util.List;

public record LenientSweepAssignmentCodeLengthRule(int maxLength) implements LenientSweepAssignmentRule {
    @Override
    public List<String> check(LenientSweepAssignment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
