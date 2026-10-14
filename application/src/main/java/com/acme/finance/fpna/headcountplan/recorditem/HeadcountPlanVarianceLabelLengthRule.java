package com.acme.finance.fpna.headcountplan.recorditem;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanVarianceLabelLengthRule(int maxLength) implements HeadcountPlanVarianceRule {
    @Override
    public List<String> check(HeadcountPlanVariance item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
