package com.acme.finance.fpna.headcountplan.template;

import java.util.ArrayList;
import java.util.List;

public record LenientHeadcountPlanOverrideRequiredCodeRule(String message) implements LenientHeadcountPlanOverrideRule {
    @Override
    public List<String> check(LenientHeadcountPlanOverride item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
