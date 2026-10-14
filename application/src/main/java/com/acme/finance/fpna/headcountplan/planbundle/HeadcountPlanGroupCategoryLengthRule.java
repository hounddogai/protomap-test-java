package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanGroupCategoryLengthRule(int maxLength) implements HeadcountPlanGroupRule {
    @Override
    public List<String> check(HeadcountPlanGroup item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
