package com.acme.finance.investor.allocation.metric;

import java.util.ArrayList;
import java.util.List;

public record AllocationTierLabelLengthRule(int maxLength) implements AllocationTierRule {
    @Override
    public List<String> check(AllocationTier item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
