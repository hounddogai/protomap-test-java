package com.acme.finance.closeops.accrual.window;

import java.util.ArrayList;
import java.util.List;

public record AccrualAllocationSegmentLengthRule(int maxLength) implements AccrualAllocationRule {
    @Override
    public List<String> check(AccrualAllocation item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
