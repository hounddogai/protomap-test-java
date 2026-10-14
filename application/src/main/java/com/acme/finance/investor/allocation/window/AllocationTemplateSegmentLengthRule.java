package com.acme.finance.investor.allocation.window;

import java.util.ArrayList;
import java.util.List;

public record AllocationTemplateSegmentLengthRule(int maxLength) implements AllocationTemplateRule {
    @Override
    public List<String> check(AllocationTemplate item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
