package com.acme.finance.fpna.headcountplan.preference;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanOverrideNameLengthRule(int maxLength) implements HeadcountPlanOverrideRule {
    @Override
    public List<String> check(HeadcountPlanOverride item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
