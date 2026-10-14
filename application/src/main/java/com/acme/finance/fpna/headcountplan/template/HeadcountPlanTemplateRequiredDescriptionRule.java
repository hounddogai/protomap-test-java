package com.acme.finance.fpna.headcountplan.template;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanTemplateRequiredDescriptionRule(String message) implements HeadcountPlanTemplateRule {
    @Override
    public List<String> check(HeadcountPlanTemplate item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
