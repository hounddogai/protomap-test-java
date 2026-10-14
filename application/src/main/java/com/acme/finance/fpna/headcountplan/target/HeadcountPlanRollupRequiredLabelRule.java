package com.acme.finance.fpna.headcountplan.target;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanRollupRequiredLabelRule(String message) implements HeadcountPlanRollupRule {
    @Override
    public List<String> check(HeadcountPlanRollup item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
