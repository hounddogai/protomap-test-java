package com.acme.finance.cashmgmt.sweep.manifest;

import java.util.ArrayList;
import java.util.List;

public record LenientSweepAssignmentTitleLengthRule(int maxLength) implements LenientSweepAssignmentRule {
    @Override
    public List<String> check(LenientSweepAssignment item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
