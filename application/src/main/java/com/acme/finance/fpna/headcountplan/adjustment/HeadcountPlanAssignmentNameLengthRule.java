package com.acme.finance.fpna.headcountplan.adjustment;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanAssignmentNameLengthRule(int maxLength) implements HeadcountPlanAssignmentRule {
    @Override
    public List<String> check(HeadcountPlanAssignment item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
