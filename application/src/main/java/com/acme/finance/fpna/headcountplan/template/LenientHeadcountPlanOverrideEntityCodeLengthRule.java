package com.acme.finance.fpna.headcountplan.template;

import java.util.ArrayList;
import java.util.List;

public record LenientHeadcountPlanOverrideEntityCodeLengthRule(
        int maxLength) implements LenientHeadcountPlanOverrideRule {
    @Override
    public List<String> check(LenientHeadcountPlanOverride item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
