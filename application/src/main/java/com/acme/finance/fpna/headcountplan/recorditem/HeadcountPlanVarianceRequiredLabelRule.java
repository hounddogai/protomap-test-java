package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanVarianceRequiredLabelRule(String message) implements HeadcountPlanVarianceRule {
    @Override
    public List<String> check(HeadcountPlanVariance item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
