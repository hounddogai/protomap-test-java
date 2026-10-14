package com.acme.finance.closeops.consolidation.plan;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationPlanRegionLengthRule(int maxLength) implements ConsolidationPlanRule {
    @Override
    public List<String> check(ConsolidationPlan item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
