package com.acme.finance.fpna.headcountplan.forecast;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanMappingRequiredNameRule(String message) implements HeadcountPlanMappingRule {
    @Override
    public List<String> check(HeadcountPlanMapping item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
