package com.acme.finance.fpna.allocation.summary;

import java.util.ArrayList;
import java.util.List;

public record RollingAllocationSummaryLabelLengthRule(int maxLength) implements RollingAllocationSummaryRule {
    @Override
    public List<String> check(RollingAllocationSummary item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
