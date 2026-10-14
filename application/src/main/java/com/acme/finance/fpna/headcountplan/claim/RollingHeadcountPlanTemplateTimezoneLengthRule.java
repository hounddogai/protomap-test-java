package com.acme.finance.fpna.headcountplan.claim;

import java.util.ArrayList;
import java.util.List;

public record RollingHeadcountPlanTemplateTimezoneLengthRule(
        int maxLength) implements RollingHeadcountPlanTemplateRule {
    @Override
    public List<String> check(RollingHeadcountPlanTemplate item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
