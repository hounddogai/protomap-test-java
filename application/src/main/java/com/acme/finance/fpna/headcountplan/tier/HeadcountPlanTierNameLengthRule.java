package com.acme.finance.fpna.headcountplan.tier;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanTierNameLengthRule(int maxLength) implements HeadcountPlanTierRule {
    @Override
    public List<String> check(HeadcountPlanTier item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
