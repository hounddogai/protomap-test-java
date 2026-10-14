package com.acme.finance.investor.allocation.pendingallocationadjustment;

import java.util.ArrayList;
import java.util.List;

public record CappedAllocationAdjustmentLabelLengthRule(int maxLength) implements CappedAllocationAdjustmentRule {
    @Override
    public List<String> check(CappedAllocationAdjustment item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
