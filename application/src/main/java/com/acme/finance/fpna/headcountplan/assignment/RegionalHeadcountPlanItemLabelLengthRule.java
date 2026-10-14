package com.acme.finance.fpna.headcountplan.assignment;

import java.util.ArrayList;
import java.util.List;

public record RegionalHeadcountPlanItemLabelLengthRule(int maxLength) implements RegionalHeadcountPlanItemRule {
    @Override
    public List<String> check(RegionalHeadcountPlanItem item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
