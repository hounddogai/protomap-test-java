package com.acme.finance.taxops.filing.audit;

import java.util.ArrayList;
import java.util.List;

public record FilingPlanRequiredRegionRule(String message) implements FilingPlanRule {
    @Override
    public List<String> check(FilingPlan item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
