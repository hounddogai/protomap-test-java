package com.acme.finance.fpna.allocation.summary;

import java.util.ArrayList;
import java.util.List;

public record RollingAllocationSummaryRequiredLabelRule(String message) implements RollingAllocationSummaryRule {
    @Override
    public List<String> check(RollingAllocationSummary item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
