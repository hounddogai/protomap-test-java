package com.acme.finance.fpna.planversion.tier;

import java.util.ArrayList;
import java.util.List;

public record TieredPlanVersionRuleLabelLengthRule(int maxLength) implements TieredPlanVersionRuleRule {
    @Override
    public List<String> check(TieredPlanVersionRule item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
