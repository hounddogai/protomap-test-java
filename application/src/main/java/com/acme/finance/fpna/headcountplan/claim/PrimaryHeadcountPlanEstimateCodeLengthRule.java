package com.acme.finance.fpna.headcountplan.claim;

import java.util.ArrayList;
import java.util.List;

public record PrimaryHeadcountPlanEstimateCodeLengthRule(int maxLength) implements PrimaryHeadcountPlanEstimateRule {
    @Override
    public List<String> check(PrimaryHeadcountPlanEstimate item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
