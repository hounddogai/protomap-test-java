package com.acme.finance.fpna.headcountplan.target;

import java.util.ArrayList;
import java.util.List;

public record RegionalHeadcountPlanTierRequiredContactEmailRule(
        String message) implements RegionalHeadcountPlanTierRule {
    @Override
    public List<String> check(RegionalHeadcountPlanTier item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
