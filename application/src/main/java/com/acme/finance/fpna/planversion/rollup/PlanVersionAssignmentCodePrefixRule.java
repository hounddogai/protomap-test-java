package com.acme.finance.fpna.planversion.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PlanVersionAssignmentCodePrefixRule(String prefix) implements PlanVersionAssignmentRule {
    @Override
    public List<String> check(PlanVersionAssignment item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
