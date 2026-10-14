package com.acme.finance.investor.allocation.rule;

import java.util.ArrayList;
import java.util.List;

public record AllocationScheduleExternalRefLengthRule(int maxLength) implements AllocationScheduleRule {
    @Override
    public List<String> check(AllocationSchedule item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
