package com.acme.finance.fpna.headcountplan.preference;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanOverrideRequiredGlAccountRule(String message) implements HeadcountPlanOverrideRule {
    @Override
    public List<String> check(HeadcountPlanOverride item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
