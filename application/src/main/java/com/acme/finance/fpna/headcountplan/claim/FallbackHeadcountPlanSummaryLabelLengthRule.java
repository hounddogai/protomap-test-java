package com.acme.finance.fpna.headcountplan.claim;

import java.util.ArrayList;
import java.util.List;

public record FallbackHeadcountPlanSummaryLabelLengthRule(int maxLength) implements FallbackHeadcountPlanSummaryRule {
    @Override
    public List<String> check(FallbackHeadcountPlanSummary item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
