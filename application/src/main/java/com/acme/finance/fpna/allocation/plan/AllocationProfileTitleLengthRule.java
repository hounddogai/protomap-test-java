package com.acme.finance.fpna.allocation.plan;

import java.util.ArrayList;
import java.util.List;

public record AllocationProfileTitleLengthRule(int maxLength) implements AllocationProfileRule {
    @Override
    public List<String> check(AllocationProfile item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
