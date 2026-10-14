package com.acme.finance.fpna.allocation.mapping;

import java.util.ArrayList;
import java.util.List;

public record ScheduledAllocationProfileLabelLengthRule(int maxLength) implements ScheduledAllocationProfileRule {
    @Override
    public List<String> check(ScheduledAllocationProfile item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
