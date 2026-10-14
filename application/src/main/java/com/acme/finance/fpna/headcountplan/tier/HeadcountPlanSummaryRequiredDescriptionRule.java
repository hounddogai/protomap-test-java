package com.acme.finance.fpna.headcountplan.tier;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanSummaryRequiredDescriptionRule(String message) implements HeadcountPlanSummaryRule {
    @Override
    public List<String> check(HeadcountPlanSummary item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
