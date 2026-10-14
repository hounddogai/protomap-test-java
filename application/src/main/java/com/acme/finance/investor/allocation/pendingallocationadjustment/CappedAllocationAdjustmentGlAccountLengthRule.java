package com.acme.finance.investor.allocation.pendingallocationadjustment;

import java.util.ArrayList;
import java.util.List;

public record CappedAllocationAdjustmentGlAccountLengthRule(int maxLength) implements CappedAllocationAdjustmentRule {
    @Override
    public List<String> check(CappedAllocationAdjustment item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
