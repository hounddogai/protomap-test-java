package com.acme.finance.fpna.allocation.preference;

import java.util.ArrayList;
import java.util.List;

public record AllocationGroupTitleLengthRule(int maxLength) implements AllocationGroupRule {
    @Override
    public List<String> check(AllocationGroup item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
