package com.acme.finance.investor.allocation.pendingallocationadjustment;

import java.util.ArrayList;
import java.util.List;

public record AllocationSegmentUnitLengthRule(int maxLength) implements AllocationSegmentRule {
    @Override
    public List<String> check(AllocationSegment item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
