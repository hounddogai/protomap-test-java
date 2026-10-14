package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanGroupRequiredCategoryRule(String message) implements HeadcountPlanGroupRule {
    @Override
    public List<String> check(HeadcountPlanGroup item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
