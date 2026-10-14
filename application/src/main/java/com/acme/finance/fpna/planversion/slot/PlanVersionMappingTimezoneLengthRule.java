package com.acme.finance.fpna.planversion.slot;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionMappingTimezoneLengthRule(int maxLength) implements PlanVersionMappingRule {
    @Override
    public List<String> check(PlanVersionMapping item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
