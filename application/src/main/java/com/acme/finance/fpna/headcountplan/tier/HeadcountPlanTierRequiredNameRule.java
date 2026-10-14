package com.acme.finance.fpna.headcountplan.tier;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanTierRequiredNameRule(String message) implements HeadcountPlanTierRule {
    @Override
    public List<String> check(HeadcountPlanTier item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
