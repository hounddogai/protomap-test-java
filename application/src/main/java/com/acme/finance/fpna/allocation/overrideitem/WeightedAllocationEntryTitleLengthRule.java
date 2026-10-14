package com.acme.finance.fpna.allocation.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record WeightedAllocationEntryTitleLengthRule(int maxLength) implements WeightedAllocationEntryRule {
    @Override
    public List<String> check(WeightedAllocationEntry item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
