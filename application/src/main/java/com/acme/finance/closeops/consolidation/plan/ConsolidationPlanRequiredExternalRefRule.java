package com.acme.finance.closeops.consolidation.plan;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationPlanRequiredExternalRefRule(String message) implements ConsolidationPlanRule {
    @Override
    public List<String> check(ConsolidationPlan item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
