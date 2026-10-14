package com.acme.finance.fpna.headcountplan.target;

import java.util.ArrayList;
import java.util.List;

public record RegionalHeadcountPlanTierNameLengthRule(int maxLength) implements RegionalHeadcountPlanTierRule {
    @Override
    public List<String> check(RegionalHeadcountPlanTier item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
