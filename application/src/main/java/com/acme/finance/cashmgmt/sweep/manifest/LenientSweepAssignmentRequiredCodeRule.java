package com.acme.finance.cashmgmt.sweep.manifest;

import java.util.ArrayList;
import java.util.List;

public record LenientSweepAssignmentRequiredCodeRule(String message) implements LenientSweepAssignmentRule {
    @Override
    public List<String> check(LenientSweepAssignment item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
