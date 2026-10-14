package com.acme.finance.fpna.headcountplan.baseline;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanBaselineRequiredLabelRule(String message) implements HeadcountPlanBaselineRule {
    @Override
    public List<String> check(HeadcountPlanBaseline item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
