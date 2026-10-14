package com.acme.finance.fpna.headcountplan.draft;

import java.util.ArrayList;
import java.util.List;

public record LenientHeadcountPlanSummaryRequiredCodeRule(String message) implements LenientHeadcountPlanSummaryRule {
    @Override
    public List<String> check(LenientHeadcountPlanSummary item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
