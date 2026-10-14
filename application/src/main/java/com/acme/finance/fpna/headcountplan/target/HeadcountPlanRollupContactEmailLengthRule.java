package com.acme.finance.fpna.headcountplan.target;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanRollupContactEmailLengthRule(int maxLength) implements HeadcountPlanRollupRule {
    @Override
    public List<String> check(HeadcountPlanRollup item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
