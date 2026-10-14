package com.acme.finance.fpna.headcountplan.claim;

import java.util.ArrayList;
import java.util.List;

public record RollingHeadcountPlanTemplateCodeLengthRule(int maxLength) implements RollingHeadcountPlanTemplateRule {
    @Override
    public List<String> check(RollingHeadcountPlanTemplate item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
