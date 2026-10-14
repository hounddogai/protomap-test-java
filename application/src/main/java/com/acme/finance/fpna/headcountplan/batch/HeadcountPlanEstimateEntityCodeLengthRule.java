package com.acme.finance.fpna.headcountplan.batch;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanEstimateEntityCodeLengthRule(int maxLength) implements HeadcountPlanEstimateRule {
    @Override
    public List<String> check(HeadcountPlanEstimate item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
